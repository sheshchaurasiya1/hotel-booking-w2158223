package com.westminster.hotel.repository;

import com.westminster.hotel.model.Booking;
import java.util.List;

public interface BookingRepository extends CrudStore<Booking, Long> {
    List<Booking> findByRoomId(Long roomId);
    List<Booking> findByGuestId(Long guestId);
}
