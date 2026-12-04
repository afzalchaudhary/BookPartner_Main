// Defines the handler package
package com.cg.handler;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Author repository
import com.cg.repository.AuthorRepository;

// Imports the repository event handler annotation
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;

// Imports the annotation for handling creation events
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;

// Imports the component annotation
import org.springframework.stereotype.Component;

// Imports HTTP status codes
import org.springframework.http.HttpStatus;

// Imports the exception used to return HTTP errors
import org.springframework.web.server.ResponseStatusException;

// Registers this class as a Spring component
@Component

// Handles repository events for Author
@RepositoryEventHandler(Author.class)
public class AuthorEventHandler {

    // Stores the AuthorRepository dependency
    private final AuthorRepository authorRepository;

    // Injects the repository through the constructor
    public AuthorEventHandler(AuthorRepository authorRepository) {

        // Initializes the repository
        this.authorRepository = authorRepository;

    } // End of constructor

    // Executes before a new author is created
    @HandleBeforeCreate
    public void beforeCreate(Author author) {

        // Checks whether the author ID is provided
        if (author.getAuId() != null) {

            // Checks whether the author ID already exists
            if (authorRepository.existsById(author.getAuId())) {

                // Rejects duplicate author IDs with HTTP 409
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Author already exists with ID: "
                                + author.getAuId()
                );

            } // End of duplicate check

        } // End of null check

    } // End of beforeCreate method

} // End of AuthorEventHandler