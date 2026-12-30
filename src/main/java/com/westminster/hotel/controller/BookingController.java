package com.westminster.hotel.controller;

import com.westminster.hotel.model.Booking;
import com.westminster.hotel.model.BookingSummary;
import com.westminster.hotel.model.CancellationQuote;
import com.westminster.hotel.service.BookingService;
import com.westminster.hotel.service.CancellationPolicyService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;
    private final CancellationPolicyService cancellationPolicyService;

    public BookingController(BookingService bookingService, CancellationPolicyService cancellationPolicyService) {
        this.bookingService = bookingService;
        this.cancellationPolicyService = cancellationPolicyService;
    }

    @GetMapping
    @Operation(summary = "List all bookings", description = "Returns all bookings in the system.")
    public List<Booking> getAll() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Returns a single booking or 404 if not found.")
    public Booking getById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @PostMapping
    @Operation(summary = "Create a booking", description = "Validates dates, checks overlap conflicts, and computes seasonal total price.")
    public ResponseEntity<Booking> create(@Valid @RequestBody Booking booking) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(booking));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a booking", description = "Updates an existing booking after re-validating dates and overlap rules.")
    public Booking update(@PathVariable Long id, @Valid @RequestBody Booking booking) {
        return bookingService.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a booking", description = "Cancels and removes a booking by ID.")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    @Operation(summary = "Get booking revenue summary", description = "Returns total bookings, total revenue, average value, and breakdown by room type.")
    public BookingSummary getSummary() {
        return bookingService.getSummary();
    }

    @GetMapping("/{id}/cancellation-quote")
    @Operation(summary = "Calculate cancellation refund quote", description = "Personal extension (F9): computes tiered refund amount based on days before check-in.")
    public CancellationQuote getCancellationQuote(
            @PathVariable Long id,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate cancellationDate) {
        return cancellationPolicyService.calculateRefundQuote(id, cancellationDate);
    }
}
