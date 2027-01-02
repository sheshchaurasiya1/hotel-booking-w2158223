package com.westminster.hotel.repository;

import com.westminster.hotel.model.Guest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryGuestRepository implements GuestRepository {
    private final Map<Long, Guest> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryGuestRepository() {
        save(new Guest(1L, "Aarav Sharma", "aarav.sharma@example.com", "GOLD"));
        save(new Guest(2L, "Maya Patel", "maya.patel@example.com", "SILVER"));
        save(new Guest(3L, "Oliver Grant", "oliver.grant@example.com", "STANDARD"));
        save(new Guest(4L, "Sophia Bennett", "sophia.bennett@example.com", "PLATINUM"));
        save(new Guest(5L, "Liam Chen", "liam.chen@example.com", "STANDARD"));
        idGenerator.set(6);
    }

    @Override
    public List<Guest> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public Optional<Guest> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public Guest save(Guest guest) {
        if (guest.getId() == null) {
            guest.setId(idGenerator.getAndIncrement());
        }
        store.put(guest.getId(), guest);
        return guest;
    }

    @Override
    public void deleteById(Long id) { store.remove(id); }

    @Override
    public boolean existsById(Long id) { return store.containsKey(id); }
}
