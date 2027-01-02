package com.westminster.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.westminster.hotel.exception.BookingConflictException;
import com.westminster.hotel.exception.BookingNotFoundException;
import com.westminster.hotel.exception.GuestNotFoundException;
import com.westminster.hotel.exception.InvalidBookingException;
import com.westminster.hotel.exception.RoomNotFoundException;
import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.BookingSummary;
import com.westminster.hotel.model.Guest;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.model.SingleRoom;
import com.westminster.hotel.pricing.PricingRule;
import com.westminster.hotel.repository.BookingRepository;
import com.westminster.hotel.repository.GuestRepository;
import com.westminster.hotel.repository.RoomRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private PricingRule pricingRule;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void createBookingCalculatesTotalAndSaves() {
        Room room = new SingleRoom(1L, 1L, "101", 80.0);
        Guest guest = new Guest(1L, "Aarav Sharma", "aarav@example.com", "GOLD");
        Booking request = new Booking(null, 1L, 1L, "Aarav Sharma",
                LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12), 0.0);

        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(guestRepository.findById(1L)).thenReturn(Optional.of(guest));
        when(bookingRepository.findByRoomId(1L)).thenReturn(List.of());
        when(pricingRule.calculateTotal(room, request.getCheckIn(), request.getCheckOut())).thenReturn(160.0);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> {
            Booking b = inv.getArgument(0);
            b.setId(10L);
            return b;
        });

        Booking saved = bookingService.createBooking(request);
        assertEquals(10L, saved.getId());
        assertEquals(160.0, saved.getTotalPrice());
    }

    @Test
    void createBookingThrowsWhenRoomNotFound() {
        Booking request = new Booking(null, 99L, 1L, "Aarav",
                LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12), 0.0);
        when(roomRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RoomNotFoundException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void createBookingThrowsWhenGuestNotFound() {
        Room room = new SingleRoom(1L, 1L, "101", 80.0);
        Booking request = new Booking(null, 1L, 99L, "Unknown",
                LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12), 0.0);
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(guestRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(GuestNotFoundException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void createBookingThrowsOnInvalidDateRange() {
        Room room = new SingleRoom(1L, 1L, "101", 80.0);
        Guest guest = new Guest(1L, "Aarav", "aarav@example.com", "GOLD");
        Booking request = new Booking(null, 1L, 1L, "Aarav",
                LocalDate.of(2026, 3, 15), LocalDate.of(2026, 3, 15), 0.0);
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(guestRepository.findById(1L)).thenReturn(Optional.of(guest));
        assertThrows(InvalidBookingException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void createBookingThrowsOnOverlappingDates() {
        Room room = new SingleRoom(1L, 1L, "101", 80.0);
        Guest guest = new Guest(1L, "Aarav", "aarav@example.com", "GOLD");
        Booking existing = new Booking(1L, 1L, 1L, "Aarav",
                LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 15), 500.0);
        Booking request = new Booking(null, 1L, 1L, "Maya",
                LocalDate.of(2026, 7, 12), LocalDate.of(2026, 7, 16), 0.0);

        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));
        when(guestRepository.findById(1L)).thenReturn(Optional.of(guest));
        when(bookingRepository.findByRoomId(1L)).thenReturn(List.of(existing));

        assertThrows(BookingConflictException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void getBookingByIdThrowsWhenMissing() {
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(BookingNotFoundException.class, () -> bookingService.getBookingById(999L));
    }

    @Test
    void getSummaryAggregatesRevenueAndCount() {
        Booking b1 = new Booking(1L, 1L, 1L, "Aarav", LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 2), 100.0);
        Booking b2 = new Booking(2L, 1L, 2L, "Maya", LocalDate.of(2026, 3, 5), LocalDate.of(2026, 3, 7), 200.0);
        when(bookingRepository.findAll()).thenReturn(List.of(b1, b2));
        when(roomRepository.findById(1L)).thenReturn(Optional.of(new SingleRoom(1L, 1L, "101", 80.0)));

        BookingSummary summary = bookingService.getSummary();
        assertEquals(2L, summary.getTotalBookings());
        assertEquals(300.0, summary.getTotalRevenue());
        assertEquals(150.0, summary.getAverageBookingValue());
    }
}
