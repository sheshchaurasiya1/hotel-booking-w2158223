package com.westminster.hotel.repository;

import com.westminster.hotel.model.Booking;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookingRepository implements BookingRepository {
    private final Map<Long, Booking> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryBookingRepository() {
        save(new Booking(1L, 1L, 1L, "Aarav Sharma", LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12), 160.0));
        save(new Booking(2L, 2L, 2L, "Maya Patel", LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 4), 468.75));
        save(new Booking(3L, 3L, 3L, "Oliver Grant", LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), 1012.50));
        save(new Booking(4L, 4L, 4L, "Sophia Bennett", LocalDate.of(2026, 4, 15), LocalDate.of(2026, 4, 17), 150.0));
        save(new Booking(5L, 5L, 5L, "Liam Chen", LocalDate.of(2026, 8, 5), LocalDate.of(2026, 8, 7), 337.50));
        idGenerator.set(6);
    }

    @Override
    public List<Booking> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public Optional<Booking> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public Booking save(Booking booking) {
        if (booking.getId() == null) {
            booking.setId(idGenerator.getAndIncrement());
        }
        store.put(booking.getId(), booking);
        return booking;
    }

    @Override
    public void deleteById(Long id) { store.remove(id); }

    @Override
    public boolean existsById(Long id) { return store.containsKey(id); }

    @Override
    public List<Booking> findByRoomId(Long roomId) {
        return store.values().stream()
                .filter(b -> roomId.equals(b.getRoomId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findByGuestId(Long guestId) {
        return store.values().stream()
                .filter(b -> guestId.equals(b.getGuestId()))
                .collect(Collectors.toList());
    }
}
