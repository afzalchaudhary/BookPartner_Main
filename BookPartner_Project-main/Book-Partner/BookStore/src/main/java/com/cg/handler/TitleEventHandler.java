// Defines the package for event handlers
package com.cg.handler;

// Imports the Title entity
import com.cg.entity.Title;

// Imports the Title repository
import com.cg.repository.TitleRepository;

// Imports the annotation for handling creation events
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;

// Imports the repository event handler annotation
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;

// Registers the class as a Spring component
import org.springframework.stereotype.Component;

// Imports HTTP status codes
import org.springframework.http.HttpStatus;

// Imports the exception used to return HTTP errors
import org.springframework.web.server.ResponseStatusException;

// Registers this class as a Spring-managed component
@Component

// Handles repository events related to Title
@RepositoryEventHandler(Title.class)
public class TitleEventHandler {

    // Repository used to access title records
    private final TitleRepository titleRepository;

    // Constructor-based dependency injection
    public TitleEventHandler(TitleRepository titleRepository) {

        // Assigns the injected repository
        this.titleRepository = titleRepository;
    }

    // Executes before creating a new title
    @HandleBeforeCreate
    public void beforeCreate(Title title) {

        // Checks whether the title ID is provided
        if (title.getTitleId() != null) {

            // Checks whether the title ID already exists
            if (titleRepository.existsById(title.getTitleId())) {

                // Returns HTTP 409 for duplicate title IDs
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Title already exists with ID: "
                                + title.getTitleId()
                );
            }
        }
    }
}