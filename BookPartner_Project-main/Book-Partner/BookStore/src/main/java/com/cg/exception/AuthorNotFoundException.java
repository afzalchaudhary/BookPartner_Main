// Defines the package in which the exception class belongs
package com.cg.exception;

// Declares a custom exception class
// Extends RuntimeException to make it an unchecked exception
public class AuthorNotFoundException extends RuntimeException {

    // Declares the constructor of the custom exception
    public AuthorNotFoundException(String message) {

        // Passes the received error message to the parent constructor
        super(message);

    } // End of constructor

} // End of AuthorNotFoundException class
