package com.startingpoint.backend.service;

public class DspFailedException extends RuntimeException {

    public DspFailedException(String message) {
        super(message);
    }
}