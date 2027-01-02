package com.westminster.hotel.service;

import com.westminster.hotel.exception.RoomNotFoundException;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.repository.RoomRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getRoomsByType(String type) {
        if (type == null || type.isBlank()) {
            return roomRepository.findAll();
        }
        return roomRepository.findByType(type.trim());
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id: " + id));
    }

    public Room createRoom(Room room) {
        room.setId(null);
        return roomRepository.save(room);
    }

    public Room updateRoom(Long id, Room updated) {
        Room existing = getRoomById(id);
        existing.setHotelId(updated.getHotelId());
        existing.setRoomNumber(updated.getRoomNumber());
        existing.setBaseRate(updated.getBaseRate());
        return roomRepository.save(existing);
    }

    public void deleteRoom(Long id) {
        getRoomById(id);
        roomRepository.deleteById(id);
    }
}
