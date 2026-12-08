package com.cg.config;

import com.cg.entity.discounts;
import com.cg.entity.stores;
import com.cg.handler.StoreValidator;
import com.cg.projection.StoreDiscountProjection;
import com.cg.projection.StoreProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.core.event.ValidatingRepositoryEventListener;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class StoreRestConfig implements RepositoryRestConfigurer {

    private final StoreValidator storeValidator;

    @Autowired
    public StoreRestConfig(StoreValidator storeValidator) {
        this.storeValidator = storeValidator;
    }

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        // Expose IDs in JSON responses
        config.exposeIdsFor(stores.class, discounts.class);

        // Register projections
        config.getProjectionConfiguration()
                .addProjection(StoreProjection.class)
                .addProjection(StoreDiscountProjection.class);

        // Restrict DELETE, PATCH, and PUT-for-creation on stores
        config.getExposureConfiguration()
                .forDomainType(stores.class)
                .withItemExposure((metadata, httpMethods) ->
                        httpMethods.disable(HttpMethod.DELETE, HttpMethod.PATCH))
                .withCollectionExposure((metadata, httpMethods) ->
                        httpMethods.disable(HttpMethod.DELETE, HttpMethod.PATCH))
                .disablePutForCreation();

        // Keep discounts completely read-only (item, collection, and association endpoints)
        config.getExposureConfiguration()
                .forDomainType(discounts.class)
                .withItemExposure((metadata, httpMethods) ->
                        httpMethods.disable(HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE))
                .withCollectionExposure((metadata, httpMethods) ->
                        httpMethods.disable(HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE))
                .withAssociationExposure((metadata, httpMethods) ->
                        httpMethods.disable(HttpMethod.POST, HttpMethod.PUT, HttpMethod.PATCH, HttpMethod.DELETE));
    }

    @Override
    public void configureValidatingRepositoryEventListener(ValidatingRepositoryEventListener validatingListener) {
        validatingListener.addValidator("beforeCreate", storeValidator);
        validatingListener.addValidator("beforeSave", storeValidator);
    }
}