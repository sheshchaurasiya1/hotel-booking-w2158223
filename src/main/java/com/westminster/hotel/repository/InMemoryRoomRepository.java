package com.westminster.hotel.repository;

import com.westminster.hotel.model.DoubleRoom;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.model.SingleRoom;
import com.westminster.hotel.model.Suite;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryRoomRepository implements RoomRepository {
    private final Map<Long, Room> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public InMemoryRoomRepository() {
        save(new SingleRoom(1L, 1L, "101", 80.0));
        save(new DoubleRoom(2L, 1L, "102", 100.0));
        save(new Suite(3L, 1L, "201", 180.0));
        save(new SingleRoom(4L, 2L, "105", 75.0));
        save(new DoubleRoom(5L, 2L, "205", 110.0));
        save(new Suite(6L, 3L, "301", 200.0));
        idGenerator.set(7);
    }

    @Override
    public List<Room> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public Optional<Room> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public Room save(Room room) {
        if (room.getId() == null) {
            room.setId(idGenerator.getAndIncrement());
        }
        store.put(room.getId(), room);
        return room;
    }

    @Override
    public void deleteById(Long id) { store.remove(id); }

    @Override
    public boolean existsById(Long id) { return store.containsKey(id); }

    @Override
    public List<Room> findByHotelId(Long hotelId) {
        return store.values().stream()
                .filter(r -> hotelId.equals(r.getHotelId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Room> findByType(String type) {
        return store.values().stream()
                .filter(r -> r.getRoomType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}
