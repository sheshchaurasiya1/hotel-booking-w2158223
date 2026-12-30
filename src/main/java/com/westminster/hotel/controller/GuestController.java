package com.westminster.hotel.controller;

import com.westminster.hotel.model.Guest;
import com.westminster.hotel.service.GuestService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/guests")
public class GuestController {
    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @GetMapping
    @Operation(summary = "List all guests", description = "Returns all registered guests.")
    public List<Guest> getAll() {
        return guestService.getAllGuests();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get guest by ID", description = "Returns a single guest or 404 if not found.")
    public Guest getById(@PathVariable Long id) {
        return guestService.getGuestById(id);
    }

    @PostMapping
    @Operation(summary = "Create a guest", description = "Validates and registers a new guest.")
    public ResponseEntity<Guest> create(@Valid @RequestBody Guest guest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guestService.createGuest(guest));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a guest", description = "Updates an existing guest by ID.")
    public Guest update(@PathVariable Long id, @Valid @RequestBody Guest guest) {
        return guestService.updateGuest(id, guest);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a guest", description = "Deletes a guest by ID.")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        guestService.deleteGuest(id);
        return ResponseEntity.noContent().build();
    }
}
