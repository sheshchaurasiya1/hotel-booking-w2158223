package com.westminster.hotel.service;

import com.westminster.hotel.exception.HotelNotFoundException;
import com.westminster.hotel.model.Hotel;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.repository.HotelRepository;
import com.westminster.hotel.repository.RoomRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;

    public HotelService(HotelRepository hotelRepository, RoomRepository roomRepository) {
        this.hotelRepository = hotelRepository;
        this.roomRepository = roomRepository;
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + id));
    }

    public List<Room> getRoomsByHotelId(Long hotelId) {
        getHotelById(hotelId);
        return roomRepository.findByHotelId(hotelId);
    }

    public Hotel createHotel(Hotel hotel) {
        hotel.setId(null);
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Long id, Hotel updated) {
        Hotel existing = getHotelById(id);
        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setAddress(updated.getAddress());
        existing.setStarRating(updated.getStarRating());
        return hotelRepository.save(existing);
    }

    public void deleteHotel(Long id) {
        getHotelById(id);
        hotelRepository.deleteById(id);
    }
}
