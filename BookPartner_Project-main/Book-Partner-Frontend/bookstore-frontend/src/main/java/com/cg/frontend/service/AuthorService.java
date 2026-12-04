// Defines the frontend service package
package com.cg.frontend.service;

// Imports the Author DTO
import com.cg.frontend.dto.AuthorDto;

// Imports HTTP response handling
import org.springframework.http.ResponseEntity;

// Imports the service annotation
import org.springframework.stereotype.Service;

// Imports the REST client
import org.springframework.web.client.RestClient;

// Registers this class as a Spring service
@Service
public class AuthorService {

    // Stores the REST client dependency
    private final RestClient restClient;

    // Injects the REST client through the constructor
    public AuthorService(RestClient restClient) {

        // Initializes the REST client
        this.restClient = restClient;

    } // End of constructor


    // PAGE 1: VIEW ALL AUTHORS

    // Retrieves author records from the backend
    public ResponseEntity<String> getAllAuthors() {

        // Sends a GET request to the Authors API
        return restClient.get()

                // Specifies the endpoint and projection
                .uri("/authors?projection=authorDetails")

                // Retrieves the backend response
                .retrieve()

                // Returns the JSON response
                .toEntity(String.class);

    } // End of getAllAuthors


    // PAGE 2: ADD AUTHOR

    // Sends new author details to the backend
    public ResponseEntity<String> addAuthor(AuthorDto author) {

        // Sends a POST request
        return restClient.post()

                // Specifies the Authors endpoint
                .uri("/authors")

                // Sends author details in the request body
                .body(author)

                // Retrieves the backend response
                .retrieve()

                // Returns the response
                .toEntity(String.class);

    } // End of addAuthor


    // PAGE 3: UPDATE AUTHOR

    // Updates an existing author
    public ResponseEntity<String> updateAuthor(
            String auId, AuthorDto author) {

        // Prevents modification of the primary key
        if (author.auId() != null &&
                !auId.equals(author.auId())) {

            // Rejects an attempt to change the author ID
            throw new IllegalArgumentException(
                    "Author ID cannot be changed"
            );
        }

        // Checks whether the author exists before updating
        restClient.get()

                // Specifies the individual author endpoint
                .uri("/authors/{auId}", auId)

                // Retrieves the existing author
                .retrieve()

                // Completes the existence check
                .toBodilessEntity();

        // Sends a PUT request
        return restClient.put()

                // Specifies the author to update
                .uri("/authors/{auId}", auId)

                // Sends the updated author details
                .body(author)

                // Retrieves the backend response
                .retrieve()

                // Returns the response
                .toEntity(String.class);

    } // End of updateAuthor


    // PAGE 4: VIEW ASSOCIATED BOOKS

    // Retrieves books associated with an author
    public ResponseEntity<String> getAssociatedBooks(
            String auId) {

        // Checks whether the author exists
        restClient.get()

                // Specifies the individual author endpoint
                .uri("/authors/{auId}", auId)

                // Retrieves the existing author
                .retrieve()

                // Completes the existence check
                .toBodilessEntity();

        // Sends a GET request for associated books
        return restClient.get()

                // Searches by author ID using the projection
                .uri(uriBuilder -> uriBuilder
                        .path("/titleauthors/search/findByAuId")
                        .queryParam("auId", auId)
                        .queryParam("projection", "associatedBooks")
                        .build())

                // Retrieves the backend response
                .retrieve()

                // Returns the associated book records
                .toEntity(String.class);

    } // End of getAssociatedBooks

} // End of AuthorService