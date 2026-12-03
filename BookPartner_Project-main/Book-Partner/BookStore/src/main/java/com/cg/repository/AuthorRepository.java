// Defines the repository package
package com.cg.repository;

// Imports the Author entity
import com.cg.entity.Author;

// Imports JpaRepository for database operations
import org.springframework.data.jpa.repository.JpaRepository;

// Imports the annotation to control REST exposure
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Imports List to store author records
import java.util.List;

// Disables automatically generated REST endpoints
@RepositoryRestResource(exported = false)

// Defines the repository interface for Author
public interface AuthorRepository extends JpaRepository<Author, String> {

    // Retrieves authors belonging to a particular city
    List<Author> findByCity(String city);

    // Retrieves authors belonging to a particular state
    List<Author> findByState(String state);

} // End of AuthorRepository