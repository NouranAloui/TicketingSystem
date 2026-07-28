package com.example.ticketing.exceptions;

public class UnprocessableContent extends RuntimeException {
    public UnprocessableContent(String message) {
        super(message);
    }
}
