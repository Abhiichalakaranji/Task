package com.example.task.error;


public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}

