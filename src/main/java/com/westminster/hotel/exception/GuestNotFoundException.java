package com.westminster.hotel.exception;

public class GuestNotFoundException extends ResourceNotFoundException {
    public GuestNotFoundException(String message) {
        super(message);
    }
}
