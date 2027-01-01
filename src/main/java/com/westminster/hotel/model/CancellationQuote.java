package com.westminster.hotel.model;

public class CancellationQuote {
    private Long bookingId;
    private long daysUntilCheckIn;
    private int refundPercentage;
    private double refundAmount;
    private String policyTier;

    public CancellationQuote() {
    }

    public CancellationQuote(Long bookingId, long daysUntilCheckIn, int refundPercentage, double refundAmount, String policyTier) {
        this.bookingId = bookingId;
        this.daysUntilCheckIn = daysUntilCheckIn;
        this.refundPercentage = refundPercentage;
        this.refundAmount = refundAmount;
        this.policyTier = policyTier;
    }

    public Long getBookingId() { return bookingId; }
    public long getDaysUntilCheckIn() { return daysUntilCheckIn; }
    public int getRefundPercentage() { return refundPercentage; }
    public double getRefundAmount() { return refundAmount; }
    public String getPolicyTier() { return policyTier; }
}
