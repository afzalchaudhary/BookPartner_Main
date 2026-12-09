// Defines the configuration package
package com.cg.config;

// Imports the Publisher entity
import com.cg.entity.Publisher;

// Imports the Title entity
import com.cg.entity.Title;

// Imports the TitleAuthor entity
import com.cg.entity.TitleAuthor;

// Imports the RoySched entity
import com.cg.entity.RoySched;

// Imports the stores entity
import com.cg.entity.stores;

// Imports the configuration annotation
import org.springframework.context.annotation.Configuration;

// Imports HTTP methods
import org.springframework.http.HttpMethod;

// Imports Spring Data REST configuration
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

// Imports the repository configuration interface
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

// Imports CORS configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry;

// Registers this class as a Spring configuration
@Configuration
public class CommonRestConfig implements RepositoryRestConfigurer {

    // Overrides the REST configuration method
    @Override
    public void configureRepositoryRestConfiguration(
            RepositoryRestConfiguration config,
            CorsRegistry cors) {

        // Exposes the Publisher primary key
        config.exposeIdsFor(Publisher.class);

        // Configures Publisher HTTP operations
        configurePrimaryTable(config, Publisher.class);

        // Configures Title HTTP operations
        configurePrimaryTable(config, Title.class);

        // Makes TitleAuthor read-only
        configureReadOnlyTable(config, TitleAuthor.class);

        // Makes RoySched read-only
        configureReadOnlyTable(config, RoySched.class);

        // Prevents modifications through Store association endpoints
        config.getExposureConfiguration()

                // Applies restrictions to the stores entity
                .forDomainType(stores.class)

                // Allows only read operations on associations
                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ));

    } // End of REST configuration method

    // Configures primary tables with GET, POST and PUT
    private void configurePrimaryTable(
            RepositoryRestConfiguration config,
            Class<?> entityClass) {

        // Retrieves the HTTP exposure configuration
        config.getExposureConfiguration()

                // Applies restrictions to the supplied entity
                .forDomainType(entityClass)

                // Prevents PUT from creating new records
                .disablePutForCreation()

                // Allows GET and POST on collection endpoints
                .withCollectionExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                // Allows GET and PUT on individual records
                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                // Prevents direct modifications through association endpoints
                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ));

    } // End of primary table configuration

    // Configures secondary tables as read-only
    private void configureReadOnlyTable(
            RepositoryRestConfiguration config,
            Class<?> entityClass) {

        // Retrieves the HTTP exposure configuration
        config.getExposureConfiguration()

                // Applies restrictions to the supplied entity
                .forDomainType(entityClass)

                // Prevents PUT from creating records
                .disablePutForCreation()

                // Disables all collection write operations
                .withCollectionExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                // Disables all individual record write operations
                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                // Disables all association write operations
                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ));

    } // End of read-only table configuration

} // End of CommonRestConfig