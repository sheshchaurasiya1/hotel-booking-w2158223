package com.westminster.hotel.pricing;

import com.westminster.hotel.model.Room;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Standard (off-peak / no multiplier) pricing strategy.
 * Intentionally NOT annotated with @Component to avoid Spring bean ambiguity with SeasonalPricingRule.
 */
public class StandardPricingRule implements PricingRule {
    @Override
    public double calculateTotal(Room room, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return room.calculateNightlyRate() * nights;
    }
}
