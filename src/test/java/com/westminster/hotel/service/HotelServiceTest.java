package com.westminster.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.westminster.hotel.exception.HotelNotFoundException;
import com.westminster.hotel.model.Hotel;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.model.SingleRoom;
import com.westminster.hotel.repository.HotelRepository;
import com.westminster.hotel.repository.RoomRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private HotelService hotelService;

    @Test
    void getHotelByIdReturnsHotelWhenPresent() {
        Hotel hotel = new Hotel(1L, "Westminster Grand", "London", "12 Regent St", 5);
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        Hotel result = hotelService.getHotelById(1L);
        assertEquals("Westminster Grand", result.getName());
    }

    @Test
    void getHotelByIdThrowsWhenMissing() {
        when(hotelRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(HotelNotFoundException.class, () -> hotelService.getHotelById(99L));
    }

    @Test
    void getRoomsByHotelIdReturnsHotelRooms() {
        Hotel hotel = new Hotel(1L, "Westminster Grand", "London", "12 Regent St", 5);
        List<Room> rooms = List.of(new SingleRoom(1L, 1L, "101", 80.0));
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(roomRepository.findByHotelId(1L)).thenReturn(rooms);

        List<Room> result = hotelService.getRoomsByHotelId(1L);
        assertEquals(1, result.size());
        verify(roomRepository).findByHotelId(1L);
    }
}
