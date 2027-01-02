package com.westminster.hotel.repository;

import com.westminster.hotel.model.Hotel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryHotelRepository implements HotelRepository {
    private final Map<Long, Hotel> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryHotelRepository() {
        save(new Hotel(1L, "Westminster Grand", "London", "12 Regent Street, W1B 5RL", 5));
        save(new Hotel(2L, "Thames View Inn", "London", "44 Embankment, WC2N 6PB", 4));
        save(new Hotel(3L, "Marylebone Courtyard", "London", "88 Baker Street, NW1 6XE", 4));
        save(new Hotel(4L, "Camden Boutique", "London", "15 Chalk Farm Road, NW1 8AG", 3));
        save(new Hotel(5L, "Kensington Suites", "London", "102 Cromwell Road, SW7 4ES", 5));
        idGenerator.set(6);
    }

    @Override
    public List<Hotel> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public Optional<Hotel> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public Hotel save(Hotel hotel) {
        if (hotel.getId() == null) {
            hotel.setId(idGenerator.getAndIncrement());
        }
        store.put(hotel.getId(), hotel);
        return hotel;
    }

    @Override
    public void deleteById(Long id) { store.remove(id); }

    @Override
    public boolean existsById(Long id) { return store.containsKey(id); }
}
