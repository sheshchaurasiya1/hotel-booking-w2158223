package com.westminster.hotel.model;

public class SingleRoom extends Room {
    public SingleRoom() {
    }

    public SingleRoom(Long id, Long hotelId, String roomNumber, double baseRate) {
        super(id, hotelId, roomNumber, baseRate);
    }

    @Override
    public String getRoomType() {
        return "SINGLE";
    }

    @Override
    public double calculateNightlyRate() {
        return getBaseRate();
    }

    @Override
    public String getSummary() {
        return "Single Room #" + getRoomNumber() + " - GBP " + calculateNightlyRate() + "/night";
    }
}
