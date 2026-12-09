// Defines the handler package
package com.cg.handler;

// Imports the Publisher entity
import com.cg.entity.Publisher;

// Imports the Publisher repository
import com.cg.repository.PublisherRepository;

// Imports the creation event annotation
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;

// Imports the repository event handler annotation
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;

// Imports the component annotation
import org.springframework.stereotype.Component;

// Imports HTTP status codes
import org.springframework.http.HttpStatus;

// Imports the exception used to return HTTP errors
import org.springframework.web.server.ResponseStatusException;

// Registers this class as a Spring component
@Component

// Handles repository events for Publisher
@RepositoryEventHandler(Publisher.class)
public class PublisherEventHandler {

    // Stores the PublisherRepository dependency
    private final PublisherRepository publisherRepository;

    // Injects the repository through the constructor
    public PublisherEventHandler(PublisherRepository publisherRepository) {

        // Initializes the repository
        this.publisherRepository = publisherRepository;

    } // End of constructor

    // Executes before a new publisher is created
    @HandleBeforeCreate
    public void beforeCreate(Publisher publisher) {

        // Checks whether the publisher ID is provided
        if (publisher.getPubId() != null) {

            // Checks whether the publisher ID already exists
            if (publisherRepository.existsById(publisher.getPubId())) {

                // Rejects duplicate publisher IDs with HTTP 409
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Publisher already exists with ID: "
                                + publisher.getPubId()
                );

            } // End of duplicate check

        } // End of null check

    } // End of beforeCreate method

} // End of PublisherEventHandler