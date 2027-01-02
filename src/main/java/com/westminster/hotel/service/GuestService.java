package com.westminster.hotel.service;

import com.westminster.hotel.exception.GuestNotFoundException;
import com.westminster.hotel.model.Guest;
import com.westminster.hotel.repository.GuestRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GuestService {
    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    public Guest getGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() -> new GuestNotFoundException("Guest not found with id: " + id));
    }

    public Guest createGuest(Guest guest) {
        guest.setId(null);
        return guestRepository.save(guest);
    }

    public Guest updateGuest(Long id, Guest updated) {
        Guest existing = getGuestById(id);
        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setLoyaltyTier(updated.getLoyaltyTier());
        return guestRepository.save(existing);
    }

    public void deleteGuest(Long id) {
        getGuestById(id);
        guestRepository.deleteById(id);
    }
}
