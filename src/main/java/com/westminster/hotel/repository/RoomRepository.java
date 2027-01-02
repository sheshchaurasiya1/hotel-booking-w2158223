package com.westminster.hotel.repository;

import com.westminster.hotel.model.Room;
import java.util.List;

public interface RoomRepository extends CrudStore<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
    List<Room> findByType(String type);
}
