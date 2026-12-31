package com.westminster.hotel.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "roomType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = SingleRoom.class, name = "SINGLE"),
        @JsonSubTypes.Type(value = DoubleRoom.class, name = "DOUBLE"),
        @JsonSubTypes.Type(value = Suite.class, name = "SUITE")
})
public abstract class Room {
    private Long id;

    @NotNull(message = "Hotel ID is required")
    private Long hotelId;

    @NotBlank(message = "Room number is required")
    private String roomNumber;

    @Positive(message = "Base rate must be greater than zero")
    private double baseRate;

    public Room() {
    }

    protected Room(Long id, Long hotelId, String roomNumber, double baseRate) {
        this.id = id;
        this.hotelId = hotelId;
        this.roomNumber = roomNumber;
        this.baseRate = baseRate;
    }

    public abstract String getRoomType();
    public abstract double calculateNightlyRate();
    public abstract String getSummary();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public double getBaseRate() { return baseRate; }
    public void setBaseRate(double baseRate) { this.baseRate = baseRate; }
}
