package com.westminster.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.westminster.hotel.exception.BookingNotFoundException;
import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.CancellationQuote;
import com.westminster.hotel.repository.BookingRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CancellationPolicyServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    private CancellationPolicyService cancellationPolicyService;

    @BeforeEach
    void setUp() {
        cancellationPolicyService = new CancellationPolicyService(bookingRepository, 7, 2, 0.50);
    }

    @Test
    void freeCancellationWhenSevenOrMoreDaysBeforeCheckIn() {
        Booking booking = new Booking(1L, 1L, 1L, "Aarav",
                LocalDate.of(2026, 8, 20), LocalDate.of(2026, 8, 22), 200.0);
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        CancellationQuote quote = cancellationPolicyService.calculateRefundQuote(1L, LocalDate.of(2026, 8, 10));
        assertEquals(100, quote.getRefundPercentage());
        assertEquals(200.0, quote.getRefundAmount());
        assertEquals("FREE_CANCELLATION", quote.getPolicyTier());
    }

    @Test
    void partialRefundWhenBetweenTwoAndSixDaysBeforeCheckIn() {
        Booking booking = new Booking(2L, 1L, 1L, "Maya",
                LocalDate.of(2026, 8, 20), LocalDate.of(2026, 8, 22), 200.0);
        when(bookingRepository.findById(2L)).thenReturn(Optional.of(booking));

        CancellationQuote quote = cancellationPolicyService.calculateRefundQuote(2L, LocalDate.of(2026, 8, 16));
        assertEquals(50, quote.getRefundPercentage());
        assertEquals(100.0, quote.getRefundAmount());
        assertEquals("PARTIAL_REFUND", quote.getPolicyTier());
    }

    @Test
    void nonRefundableWhenLessThanTwoDaysBeforeCheckIn() {
        Booking booking = new Booking(3L, 1L, 1L, "Liam",
                LocalDate.of(2026, 8, 20), LocalDate.of(2026, 8, 22), 200.0);
        when(bookingRepository.findById(3L)).thenReturn(Optional.of(booking));

        CancellationQuote quote = cancellationPolicyService.calculateRefundQuote(3L, LocalDate.of(2026, 8, 19));
        assertEquals(0, quote.getRefundPercentage());
        assertEquals(0.0, quote.getRefundAmount());
        assertEquals("NON_REFUNDABLE", quote.getPolicyTier());
    }

    @Test
    void throwsWhenBookingMissing() {
        when(bookingRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(BookingNotFoundException.class,
                () -> cancellationPolicyService.calculateRefundQuote(99L, LocalDate.of(2026, 8, 10)));
    }
}
