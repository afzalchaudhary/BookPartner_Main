// Defines the frontend controller package
package com.cg.frontend.controller;

// Imports the frontend AuthorService
import com.cg.frontend.service.AuthorService;

// Imports ResponseEntity for HTTP responses
import org.springframework.http.ResponseEntity;

// Imports the Controller annotation
import org.springframework.stereotype.Controller;

// Imports Model for passing data to Thymeleaf
import org.springframework.ui.Model;

// Imports the GET mapping annotation
import org.springframework.web.bind.annotation.GetMapping;

// Imports ResponseBody for returning JSON
import org.springframework.web.bind.annotation.ResponseBody;

// Registers the frontend controller
@Controller
public class pageZeroController {

    // Stores the AuthorService instance
    private final AuthorService authorService;

    // Injects AuthorService through constructor injection
    public pageZeroController(AuthorService authorService) {

        // Initializes the service
        this.authorService = authorService;
    }

    // Maps the homepage URL
    @GetMapping("/")
    public String showLandingPage(Model model) {

        // Sets the homepage title
        model.addAttribute("pageTitle", "Book Partner Portal");

        // Returns the Thymeleaf template
        return "page0";
    }

    // Maps Diksha's clickable card
    @GetMapping("/authors")
    @ResponseBody
    public ResponseEntity<String> openAuthors() {

        // Retrieves author records through the frontend service
        return authorService.getAllAuthors();
    }

    // Temporary mapping for Pranali's module
    @GetMapping("/titles")
    @ResponseBody
    public String openTitles() {

        // Returns a temporary response
        return "Pranali";
    }

    // Temporary mapping for Aniket's module
    @GetMapping("/stores")
    @ResponseBody
    public String openStores() {

        // Returns a temporary response
        return "Aniket";
    }

} // End of controller