package com.hrd.hw3springbasicrestapi02.exception;

public class DumplicatedResourceException extends RuntimeException {
    public DumplicatedResourceException(String message) {
        super(message);
    }
}
