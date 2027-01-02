package com.westminster.hotel.pricing;

import com.westminster.hotel.model.Room;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SeasonalPricingRule implements PricingRule {

    private final double peakMultiplier;
    private final List<Month> peakMonths;

    public SeasonalPricingRule(SeasonalPricingProperties properties) {
        this.peakMultiplier = properties.getPeakMultiplier();
        this.peakMonths = properties.getPeakMonths();
    }

    @Override
    public double calculateTotal(Room room, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double subtotal = room.calculateNightlyRate() * nights;
        if (isPeakSeason(checkIn, checkOut)) {
            return Math.round(subtotal * peakMultiplier * 100.0) / 100.0;
        }
        return Math.round(subtotal * 100.0) / 100.0;
    }

    private boolean isPeakSeason(LocalDate checkIn, LocalDate checkOut) {
        for (LocalDate d = checkIn; d.isBefore(checkOut); d = d.plusDays(1)) {
            if (peakMonths.contains(d.getMonth())) {
                return true;
            }
        }
        return false;
    }
}
