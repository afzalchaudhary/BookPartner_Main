// Defines the frontend controller package
package com.cg.frontend.controller;

// Imports the Author DTO
import com.cg.frontend.dto.AuthorDto;

// Imports the frontend AuthorService
import com.cg.frontend.service.AuthorService;

// Imports HTTP response handling
import org.springframework.http.ResponseEntity;

// Imports the MVC controller annotation
import org.springframework.stereotype.Controller;

// Imports request mapping annotations
import org.springframework.web.bind.annotation.*;

// Registers this class as a frontend controller
@Controller

// Defines the common URL for Authors
@RequestMapping("/authors")
public class AuthorController {

    // Stores the AuthorService dependency
    private final AuthorService authorService;

    // Injects the AuthorService through the constructor
    public AuthorController(AuthorService authorService) {

        // Initializes the AuthorService
        this.authorService = authorService;
    }


    // PAGE 1: VIEW ALL AUTHORS

    // Handles GET requests
    @GetMapping

    // Returns JSON instead of an HTML template
    @ResponseBody
    public ResponseEntity<String> getAllAuthors() {

        // Retrieves all author records
        return authorService.getAllAuthors();
    }


    // PAGE 2: ADD AUTHOR

    // Handles POST requests
    @PostMapping

    // Returns the backend response
    @ResponseBody
    public ResponseEntity<String> addAuthor(
            @RequestBody AuthorDto author) {

        // Sends the author details to the backend
        return authorService.addAuthor(author);
    }


    // PAGE 3: UPDATE AUTHOR

    // Handles PUT requests using the author ID
    @PutMapping("/{auId}")

    // Returns the backend response
    @ResponseBody
    public ResponseEntity<String> updateAuthor(
            @PathVariable("auId") String auId,
            @RequestBody AuthorDto author) {

        // Updates the selected author
        return authorService.updateAuthor(auId, author);
    }


    // PAGE 4: VIEW ASSOCIATED BOOKS

    // Handles GET requests for associated books
    @GetMapping("/{auId}/books")

    // Returns the associated books as JSON
    @ResponseBody
    public ResponseEntity<String> getAssociatedBooks(
            @PathVariable("auId") String auId) {

        // Retrieves books belonging to the selected author
        return authorService.getAssociatedBooks(auId);
    }

} // End of AuthorController