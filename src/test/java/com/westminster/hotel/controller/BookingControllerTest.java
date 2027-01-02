package com.westminster.hotel.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.westminster.hotel.exception.BookingConflictException;
import com.westminster.hotel.exception.BookingNotFoundException;
import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.CancellationQuote;
import com.westminster.hotel.service.BookingService;
import com.westminster.hotel.service.CancellationPolicyService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookingService bookingService;

    @MockitoBean
    private CancellationPolicyService cancellationPolicyService;

    @Test
    void getBookingByIdReturns404WhenNotFound() throws Exception {
        when(bookingService.getBookingById(999L))
                .thenThrow(new BookingNotFoundException("Booking not found with id: 999"));

        mockMvc.perform(get("/bookings/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createBookingReturns201WhenValid() throws Exception {
        Booking saved = new Booking(1L, 1L, 1L, "Aarav Sharma",
                LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 12), 200.0);
        when(bookingService.createBooking(any(Booking.class))).thenReturn(saved);

        String body = "{\"roomId\":1,\"guestId\":1,\"guestName\":\"Aarav Sharma\",\"checkIn\":\"2026-07-10\",\"checkOut\":\"2026-07-12\"}";

        mockMvc.perform(post("/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.totalPrice").value(200.0));
    }

    @Test
    void createBookingReturns409OnConflict() throws Exception {
        when(bookingService.createBooking(any(Booking.class)))
                .thenThrow(new BookingConflictException("Room 1 is already booked"));

        String body = "{\"roomId\":1,\"guestId\":1,\"guestName\":\"Aarav Sharma\",\"checkIn\":\"2026-07-10\",\"checkOut\":\"2026-07-12\"}";

        mockMvc.perform(post("/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void deleteBookingReturns204() throws Exception {
        mockMvc.perform(delete("/bookings/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void getCancellationQuoteReturns200() throws Exception {
        CancellationQuote quote = new CancellationQuote(1L, 10, 100, 200.0, "FREE_CANCELLATION");
        when(cancellationPolicyService.calculateRefundQuote(1L, LocalDate.of(2026, 7, 1))).thenReturn(quote);

        mockMvc.perform(get("/bookings/1/cancellation-quote?cancellationDate=2026-07-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.policyTier").value("FREE_CANCELLATION"))
                .andExpect(jsonPath("$.refundPercentage").value(100));
    }
}
