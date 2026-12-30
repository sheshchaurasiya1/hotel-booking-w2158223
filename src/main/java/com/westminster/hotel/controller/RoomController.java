package com.westminster.hotel.controller;

import com.westminster.hotel.model.Room;
import com.westminster.hotel.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    @Operation(summary = "List or search rooms", description = "Lists all rooms or filters by query parameter type (SINGLE, DOUBLE, SUITE).")
    public List<Room> getAll(@RequestParam(required = false) String type) {
        return roomService.getRoomsByType(type);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room by ID", description = "Returns a single room or 404 if not found.")
    public Room getById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }

    @PostMapping
    @Operation(summary = "Create a room", description = "Validates and stores a new room.")
    public ResponseEntity<Room> create(@Valid @RequestBody Room room) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.createRoom(room));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a room", description = "Updates an existing room by ID.")
    public Room update(@PathVariable Long id, @Valid @RequestBody Room room) {
        return roomService.updateRoom(id, room);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a room", description = "Deletes a room by ID.")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }
}
