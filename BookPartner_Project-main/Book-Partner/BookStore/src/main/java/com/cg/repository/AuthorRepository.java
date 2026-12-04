// Defines the repository package
package com.cg.repository;

// Imports the Author entity
import com.cg.entity.Author;

// Imports JpaRepository for database operations
import org.springframework.data.jpa.repository.JpaRepository;

// Imports the annotation used to expose REST APIs
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Imports the annotation used to customize search endpoints
import org.springframework.data.rest.core.annotation.RestResource;

// Imports the annotation used to define URL parameters
import org.springframework.data.repository.query.Param;

// Imports List to store multiple author records
import java.util.List;

// Exposes the repository through Spring Data REST
@RepositoryRestResource(
        // Defines the API endpoint name
        path = "authors",

        // Defines the collection name in the JSON response
        collectionResourceRel = "authors"
)

// Declares the AuthorRepository interface
public interface AuthorRepository
        extends JpaRepository<Author, String> {

    // Defines the search endpoint for filtering by city
    @RestResource(path = "findByCity", rel = "findByCity")

    // Retrieves authors belonging to a particular city
    List<Author> findByCity(@Param("city") String city);

    // Defines the search endpoint for filtering by state
    @RestResource(path = "findByState", rel = "findByState")

    // Retrieves authors belonging to a particular state
    List<Author> findByState(@Param("state") String state);

} // End of AuthorRepository