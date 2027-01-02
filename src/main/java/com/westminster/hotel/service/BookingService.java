package com.westminster.hotel.service;

import com.westminster.hotel.exception.BookingConflictException;
import com.westminster.hotel.exception.BookingNotFoundException;
import com.westminster.hotel.exception.GuestNotFoundException;
import com.westminster.hotel.exception.InvalidBookingException;
import com.westminster.hotel.exception.RoomNotFoundException;
import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.BookingSummary;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.pricing.PricingRule;
import com.westminster.hotel.repository.BookingRepository;
import com.westminster.hotel.repository.GuestRepository;
import com.westminster.hotel.repository.RoomRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;
    private final PricingRule pricingRule;

    public BookingService(
            BookingRepository bookingRepository,
            RoomRepository roomRepository,
            GuestRepository guestRepository,
            PricingRule pricingRule) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.guestRepository = guestRepository;
        this.pricingRule = pricingRule;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));
    }

    public Booking createBooking(Booking request) {
        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id: " + request.getRoomId()));
        guestRepository.findById(request.getGuestId())
                .orElseThrow(() -> new GuestNotFoundException("Guest not found with id: " + request.getGuestId()));

        validateDates(request.getCheckIn(), request.getCheckOut());
        checkForOverlap(request.getRoomId(), request.getCheckIn(), request.getCheckOut(), null);

        double total = pricingRule.calculateTotal(room, request.getCheckIn(), request.getCheckOut());
        request.setId(null);
        request.setTotalPrice(total);
        return bookingRepository.save(request);
    }

    public Booking updateBooking(Long id, Booking updated) {
        Booking existing = getBookingById(id);
        Room room = roomRepository.findById(updated.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id: " + updated.getRoomId()));
        guestRepository.findById(updated.getGuestId())
                .orElseThrow(() -> new GuestNotFoundException("Guest not found with id: " + updated.getGuestId()));

        validateDates(updated.getCheckIn(), updated.getCheckOut());
        checkForOverlap(updated.getRoomId(), updated.getCheckIn(), updated.getCheckOut(), id);

        existing.setRoomId(updated.getRoomId());
        existing.setGuestId(updated.getGuestId());
        existing.setGuestName(updated.getGuestName());
        existing.setCheckIn(updated.getCheckIn());
        existing.setCheckOut(updated.getCheckOut());
        existing.setTotalPrice(pricingRule.calculateTotal(room, updated.getCheckIn(), updated.getCheckOut()));
        return bookingRepository.save(existing);
    }

    public void deleteBooking(Long id) {
        getBookingById(id);
        bookingRepository.deleteById(id);
    }

    public BookingSummary getSummary() {
        List<Booking> all = bookingRepository.findAll();
        long count = all.size();
        double revenue = all.stream()
                .mapToDouble(Booking::getTotalPrice)
                .sum();
        double roundedRevenue = Math.round(revenue * 100.0) / 100.0;
        double average = count == 0 ? 0.0 : Math.round((revenue / count) * 100.0) / 100.0;

        Map<String, Long> byRoomType = all.stream()
                .collect(Collectors.groupingBy(
                        b -> roomRepository.findById(b.getRoomId())
                                .map(Room::getRoomType)
                                .orElse("UNKNOWN"),
                        Collectors.counting()));

        return new BookingSummary(count, roundedRevenue, average, byRoomType);
    }

    private void validateDates(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            throw new InvalidBookingException("Check-out date must be after check-in date");
        }
    }

    private void checkForOverlap(Long roomId, LocalDate checkIn, LocalDate checkOut, Long excludeBookingId) {
        List<Booking> existingBookings = bookingRepository.findByRoomId(roomId);
        for (Booking existing : existingBookings) {
            if (excludeBookingId != null && excludeBookingId.equals(existing.getId())) {
                continue;
            }
            if (checkIn.isBefore(existing.getCheckOut()) && existing.getCheckIn().isBefore(checkOut)) {
                throw new BookingConflictException(
                        "Room " + roomId + " is already booked between " + existing.getCheckIn() + " and " + existing.getCheckOut());
            }
        }
    }
}
