// Defines the configuration package
package com.cg.config;
// Imports the projection for author details
import com.cg.projection.AuthorProjection;

// Imports the projection for associated books
import com.cg.projection.AssociatedBooksProjection;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Title entity
import com.cg.entity.Title;

// Imports the TitleAuthor entity
import com.cg.entity.TitleAuthor;

// Imports the relocated AuthorValidator
import com.cg.handler.AuthorValidator;

// Imports the configuration annotation
import org.springframework.context.annotation.Configuration;

// Imports HTTP methods
import org.springframework.http.HttpMethod;

// Imports repository REST configuration
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

// Imports the REST validation event listener
import org.springframework.data.rest.core.event.ValidatingRepositoryEventListener;

// Imports the REST configuration interface
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

// Imports CORS configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry;

// Registers this class as a configuration class
@Configuration
public class AuthorRestConfig implements RepositoryRestConfigurer {

    // Stores the AuthorValidator dependency
    private final AuthorValidator authorValidator;

    // Injects AuthorValidator through the constructor
    public AuthorRestConfig(AuthorValidator authorValidator) {

        // Initializes the validator
        this.authorValidator = authorValidator;

    } // End of constructor

    // Overrides the repository configuration method
    @Override
    public void configureRepositoryRestConfiguration(
            RepositoryRestConfiguration config,
            CorsRegistry cors) {

        // Exposes the author primary key
        config.exposeIdsFor(Author.class);

        // Exposes the title primary key
        config.exposeIdsFor(Title.class);

        // Exposes the TitleAuthor composite primary key
        config.exposeIdsFor(TitleAuthor.class);

// Registers the Author details projection
config.getProjectionConfiguration()
        .addProjection(AuthorProjection.class);

// Registers the associated books projection
config.getProjectionConfiguration()
        .addProjection(AssociatedBooksProjection.class);

        // Configures allowed operations for Authors
        config.getExposureConfiguration()

                // Applies restrictions to the Author entity
                .forDomainType(Author.class)

                // Disables DELETE and PATCH for individual authors
                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.DELETE,
                                HttpMethod.PATCH
                        )
                )

                // Disables DELETE and PATCH for the collection
                .withCollectionExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.DELETE,
                                HttpMethod.PATCH
                        )
                );

        // Title and TitleAuthor remain shared entities
        // Other members may require modification operations
        // Our Authors frontend will only retrieve their records

    } // End of repository configuration

    // Overrides the validation configuration method
    @Override
    public void configureValidatingRepositoryEventListener(
            ValidatingRepositoryEventListener listener) {

        // Validates author details before creating a record
        listener.addValidator("beforeCreate", authorValidator);

        // Validates author details before updating a record
        listener.addValidator("beforeSave", authorValidator);

    } // End of validation configuration

} // End of AuthorRestConfig