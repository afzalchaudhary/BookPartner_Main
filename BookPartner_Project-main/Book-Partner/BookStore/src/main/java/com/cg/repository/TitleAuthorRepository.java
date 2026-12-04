// Defines the package in which the repository belongs
package com.cg.repository;

// Imports the entity mapped to the titleauthor table
import com.cg.entity.TitleAuthor;

// Imports the composite primary key class
import com.cg.entity.TitleAuthorId;

// Imports JpaRepository for built-in database operations
import org.springframework.data.jpa.repository.JpaRepository;

// Imports the annotation used to expose REST endpoints
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Imports the annotation used to customize REST endpoints
import org.springframework.data.rest.core.annotation.RestResource;

// Imports Param to specify the search parameter name
import org.springframework.data.repository.query.Param;

// Imports List to store multiple TitleAuthor records
import java.util.List;

// Exposes this repository through Spring Data REST
@RepositoryRestResource(

        // Specifies the URL endpoint name
        path = "titleauthors",

        // Specifies the collection name in the JSON response
        collectionResourceRel = "titleauthors"
)

// Declares the TitleAuthorRepository interface
// TitleAuthor represents the entity managed by this repository
// TitleAuthorId represents the composite primary key datatype
public interface TitleAuthorRepository
        extends JpaRepository<TitleAuthor, TitleAuthorId> {

    // Customizes the REST endpoint for searching by author ID
    @RestResource(

            // Specifies the search endpoint name
            path = "findByAuId",

            // Specifies the relationship name in the HAL response
            rel = "findByAuId"
    )

    // Retrieves all titleauthor records for a particular author
    // Id_AuId refers to the auId field inside the embedded id
    // Spring Data JPA automatically generates the SQL query
    List<TitleAuthor> findById_AuId(

            // Receives the author ID from the URL parameter
            @Param("auId") String auId

    ); // End of findById_AuId method

} // End of TitleAuthorRepository interface
