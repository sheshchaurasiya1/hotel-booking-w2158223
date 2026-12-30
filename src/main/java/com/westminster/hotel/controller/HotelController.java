package com.westminster.hotel.controller;

import com.westminster.hotel.model.Hotel;
import com.westminster.hotel.model.Room;
import com.westminster.hotel.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping
    @Operation(summary = "List all hotels", description = "Returns all hotels stored in the system.")
    public List<Hotel> getAll() {
        return hotelService.getAllHotels();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get hotel by ID", description = "Returns a single hotel or 404 if not found.")
    public Hotel getById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @GetMapping("/{id}/rooms")
    @Operation(summary = "List rooms for a hotel", description = "One-to-many endpoint returning all rooms belonging to a hotel.")
    public List<Room> getRoomsByHotel(@PathVariable Long id) {
        return hotelService.getRoomsByHotelId(id);
    }

    @PostMapping
    @Operation(summary = "Create a hotel", description = "Validates and creates a new hotel record.")
    public ResponseEntity<Hotel> create(@Valid @RequestBody Hotel hotel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.createHotel(hotel));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a hotel", description = "Updates an existing hotel by ID.")
    public Hotel update(@PathVariable Long id, @Valid @RequestBody Hotel hotel) {
        return hotelService.updateHotel(id, hotel);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a hotel", description = "Deletes a hotel by ID.")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }
}
