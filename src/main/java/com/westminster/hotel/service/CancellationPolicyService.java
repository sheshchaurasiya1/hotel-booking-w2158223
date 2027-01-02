package com.westminster.hotel.service;

import com.westminster.hotel.exception.BookingNotFoundException;
import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.CancellationQuote;
import com.westminster.hotel.repository.BookingRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Personal Extension (F9): Tiered Cancellation & Refund Policy Calculator.
 */
@Service
public class CancellationPolicyService {
    private final BookingRepository bookingRepository;
    private final int freeDaysThreshold;
    private final int partialDaysThreshold;
    private final double partialRefundRate;

    public CancellationPolicyService(
            BookingRepository bookingRepository,
            @Value("${hotel.cancellation.free-days-threshold:7}") int freeDaysThreshold,
            @Value("${hotel.cancellation.partial-days-threshold:2}") int partialDaysThreshold,
            @Value("${hotel.cancellation.partial-refund-rate:0.50}") double partialRefundRate) {
        this.bookingRepository = bookingRepository;
        this.freeDaysThreshold = freeDaysThreshold;
        this.partialDaysThreshold = partialDaysThreshold;
        this.partialRefundRate = partialRefundRate;
    }

    public CancellationQuote calculateRefundQuote(Long bookingId, LocalDate cancellationDate) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + bookingId));

        LocalDate effectiveDate = cancellationDate != null ? cancellationDate : LocalDate.now();
        long daysUntilCheckIn = ChronoUnit.DAYS.between(effectiveDate, booking.getCheckIn());

        int percentage;
        String tier;
        if (daysUntilCheckIn >= freeDaysThreshold) {
            percentage = 100;
            tier = "FREE_CANCELLATION";
        } else if (daysUntilCheckIn >= partialDaysThreshold) {
            percentage = (int) Math.round(partialRefundRate * 100);
            tier = "PARTIAL_REFUND";
        } else {
            percentage = 0;
            tier = "NON_REFUNDABLE";
        }

        double refundAmount = Math.round(booking.getTotalPrice() * (percentage / 100.0) * 100.0) / 100.0;
        return new CancellationQuote(booking.getId(), daysUntilCheckIn, percentage, refundAmount, tier);
    }
}
