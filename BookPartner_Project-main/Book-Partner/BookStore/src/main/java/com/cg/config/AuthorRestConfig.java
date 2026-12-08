// Defines the configuration package
package com.cg.config;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Title entity
import com.cg.entity.Title;

// Imports the TitleAuthor entity
import com.cg.entity.TitleAuthor;

// Imports the Author validator
import com.cg.handler.AuthorValidator;

// Imports the author details projection
import com.cg.projection.AuthorProjection;

// Imports the associated books projection
import com.cg.projection.AssociatedBooksProjection;

// Imports the configuration annotation
import org.springframework.context.annotation.Configuration;

// Imports HTTP methods
import org.springframework.http.HttpMethod;

// Imports repository REST configuration
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

// Imports the validation event listener
import org.springframework.data.rest.core.event.ValidatingRepositoryEventListener;

// Imports the repository configuration interface
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

// Imports CORS configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry;

// Registers this class as a Spring configuration
@Configuration
public class AuthorRestConfig implements RepositoryRestConfigurer {

    // Stores the AuthorValidator dependency
    private final AuthorValidator authorValidator;

    // Injects the validator through the constructor
    public AuthorRestConfig(AuthorValidator authorValidator) {

        // Initializes the validator
        this.authorValidator = authorValidator;
    }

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

        // Registers the author details projection
        config.getProjectionConfiguration()
                .addProjection(AuthorProjection.class);

        // Registers the associated books projection
        config.getProjectionConfiguration()
                .addProjection(AssociatedBooksProjection.class);

        // Configures HTTP operations for Authors
        config.getExposureConfiguration()

                // Applies restrictions only to the Author entity
                .forDomainType(Author.class)

                // Prevents PUT from creating a new author
                .disablePutForCreation()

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
        // Their HTTP operations are not modified here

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