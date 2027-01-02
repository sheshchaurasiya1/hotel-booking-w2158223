package com.westminster.hotel.pricing;

import com.westminster.hotel.model.Room;
import java.time.LocalDate;

public interface PricingRule {
    double calculateTotal(Room room, LocalDate checkIn, LocalDate checkOut);
}
