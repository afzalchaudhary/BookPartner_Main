package com.cg.exception;

public class PublisherCreationNotAllowedException
        extends RuntimeException {

    public PublisherCreationNotAllowedException(String message) {
        super(message);
    }
}
