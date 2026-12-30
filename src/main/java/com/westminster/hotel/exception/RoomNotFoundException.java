package com.westminster.hotel.exception;

public class RoomNotFoundException extends ResourceNotFoundException {
    public RoomNotFoundException(String message) {
        super(message);
    }
}
