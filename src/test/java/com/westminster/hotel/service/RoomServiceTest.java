package com.westminster.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.westminster.hotel.exception.RoomNotFoundException;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.model.SingleRoom;
import com.westminster.hotel.model.Suite;
import com.westminster.hotel.repository.RoomRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RoomService roomService;

    @Test
    void getRoomByIdReturnsRoomWhenFound() {
        Room room = new SingleRoom(1L, 1L, "101", 80.0);
        when(roomRepository.findById(1L)).thenReturn(Optional.of(room));

        assertEquals("SINGLE", roomService.getRoomById(1L).getRoomType());
    }

    @Test
    void getRoomByIdThrowsWhenMissing() {
        when(roomRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(RoomNotFoundException.class, () -> roomService.getRoomById(999L));
    }

    @Test
    void getRoomsByTypeDelegatesToRepository() {
        when(roomRepository.findByType("SUITE")).thenReturn(List.of(new Suite(3L, 1L, "201", 180.0)));
        List<Room> result = roomService.getRoomsByType("SUITE");
        assertEquals(1, result.size());
        verify(roomRepository).findByType("SUITE");
    }

    @Test
    void getRoomsByTypeReturnsAllWhenBlank() {
        when(roomRepository.findAll()).thenReturn(List.of(new SingleRoom(1L, 1L, "101", 80.0)));
        List<Room> result = roomService.getRoomsByType(" ");
        assertEquals(1, result.size());
        verify(roomRepository).findAll();
    }
}
