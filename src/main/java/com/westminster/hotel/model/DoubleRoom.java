package com.westminster.hotel.model;

public class DoubleRoom extends Room {
    private static final double DOUBLE_SURCHARGE = 25.0;

    public DoubleRoom() {
    }

    public DoubleRoom(Long id, Long hotelId, String roomNumber, double baseRate) {
        super(id, hotelId, roomNumber, baseRate);
    }

    @Override
    public String getRoomType() {
        return "DOUBLE";
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate() + DOUBLE_SURCHARGE;
    }

    @Override
    public String getSummary() {
        return "Double Room #" + getRoomNumber() + " - GBP " + calculateNightlyRate() + "/night";
    }
}
