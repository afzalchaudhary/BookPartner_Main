// Defines the controller package
package com.cg.controller;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Author repository
import com.cg.repository.AuthorRepository;

// Imports ResponseEntity for HTTP responses
import org.springframework.http.ResponseEntity;

// Imports the GET mapping annotation
import org.springframework.web.bind.annotation.GetMapping;

// Imports the request mapping annotation
import org.springframework.web.bind.annotation.RequestMapping;

// Imports the REST controller annotation
import org.springframework.web.bind.annotation.RestController;

// Imports List to store author records
import java.util.List;

// Marks this class as a REST controller
@RestController

// Defines the base URL for author operations
@RequestMapping("/api/authors")
public class AuthorController {

    // Declares the repository dependency
    private final AuthorRepository authorRepository;

    // Constructor for dependency injection
    public AuthorController(AuthorRepository authorRepository) {

        // Initializes the repository
        this.authorRepository = authorRepository;

    } // End of constructor

    // Handles GET requests to retrieve all authors
    @GetMapping
    public ResponseEntity<List<Author>> getAllAuthors() {

        // Retrieves all author records from MySQL
        List<Author> authors = authorRepository.findAll();

        // Returns author records with HTTP status 200 OK
        return ResponseEntity.ok(authors);

    } // End of GET method

} // End of AuthorController
