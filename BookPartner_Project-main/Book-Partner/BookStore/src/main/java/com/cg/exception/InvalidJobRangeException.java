package com.cg.exception;

public class InvalidJobRangeException extends RuntimeException {

    public InvalidJobRangeException(String message) {
        super(message);
    }
}