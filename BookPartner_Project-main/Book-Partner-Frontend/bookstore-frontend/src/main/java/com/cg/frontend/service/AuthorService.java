// Defines the frontend service package
package com.cg.frontend.service;

// Imports the service annotation
import org.springframework.stereotype.Service;

// Imports ResponseEntity
import org.springframework.http.ResponseEntity;

// Imports RestClient
import org.springframework.web.client.RestClient;

// Registers the frontend service
@Service
public class AuthorService {

    // Stores the RestClient instance
    private final RestClient restClient;

    // Injects RestClient through constructor injection
    public AuthorService(RestClient restClient) {

        // Initializes RestClient
        this.restClient = restClient;
    }

    // Retrieves all authors from the backend
    public ResponseEntity<String> getAllAuthors() {

        // Calls the backend GET API
        return restClient.get()
                .uri("/authors")
                .retrieve()
                .toEntity(String.class);

    } // End of method

} // End of class