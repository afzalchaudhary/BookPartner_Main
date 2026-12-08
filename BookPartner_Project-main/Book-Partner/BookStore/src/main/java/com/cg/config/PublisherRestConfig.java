
package com.cg.config;

import com.cg.entity.Publisher;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class PublisherRestConfig implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(
            RepositoryRestConfiguration config,
            CorsRegistry cors) {

        config.getExposureConfiguration()
                .forDomainType(Publisher.class)
                .withItemExposure((metadata, httpMethods) ->
                        httpMethods.disable(
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        )
                );
    }
}
