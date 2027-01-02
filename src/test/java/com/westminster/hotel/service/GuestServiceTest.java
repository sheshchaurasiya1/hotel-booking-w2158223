package com.westminster.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.westminster.hotel.exception.GuestNotFoundException;
import com.westminster.hotel.model.Guest;
import com.westminster.hotel.repository.GuestRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class GuestServiceTest {

    @Mock
    private GuestRepository guestRepository;

    @InjectMocks
    private GuestService guestService;

    @Test
    void getGuestByIdReturnsGuestWhenPresent() {
        Guest guest = new Guest(1L, "Aarav Sharma", "aarav@example.com", "GOLD");
        when(guestRepository.findById(1L)).thenReturn(Optional.of(guest));

        assertEquals("GOLD", guestService.getGuestById(1L).getLoyaltyTier());
    }

    @Test
    void getGuestByIdThrowsWhenMissing() {
        when(guestRepository.findById(42L)).thenReturn(Optional.empty());
        assertThrows(GuestNotFoundException.class, () -> guestService.getGuestById(42L));
    }
}
