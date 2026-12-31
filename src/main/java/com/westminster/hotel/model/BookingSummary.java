package com.westminster.hotel.model;

import java.util.Map;

public class BookingSummary {
    private long totalBookings;
    private double totalRevenue;
    private double averageBookingValue;
    private Map<String, Long> bookingsByRoomType;

    public BookingSummary() {
    }

    public BookingSummary(long totalBookings, double totalRevenue, double averageBookingValue, Map<String, Long> bookingsByRoomType) {
        this.totalBookings = totalBookings;
        this.totalRevenue = totalRevenue;
        this.averageBookingValue = averageBookingValue;
        this.bookingsByRoomType = bookingsByRoomType;
    }

    public long getTotalBookings() { return totalBookings; }
    public double getTotalRevenue() { return totalRevenue; }
    public double getAverageBookingValue() { return averageBookingValue; }
    public Map<String, Long> getBookingsByRoomType() { return bookingsByRoomType; }
}
