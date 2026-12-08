package com.cg.exception;

public class InvalidJobIdException extends RuntimeException {

    public InvalidJobIdException(String message) {
        super(message);
    }
}