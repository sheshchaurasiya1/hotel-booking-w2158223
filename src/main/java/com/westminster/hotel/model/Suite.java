package com.westminster.hotel.model;

public class Suite extends Room {
    private static final double SUITE_MULTIPLIER = 1.5;

    public Suite() {
    }

    public Suite(Long id, Long hotelId, String roomNumber, double baseRate) {
        super(id, hotelId, roomNumber, baseRate);
    }

    @Override
    public String getRoomType() {
        return "SUITE";
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate() * SUITE_MULTIPLIER;
    }

    @Override
    public String getSummary() {
        return "Suite #" + getRoomNumber() + " - GBP " + calculateNightlyRate() + "/night";
    }
}
