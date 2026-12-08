package com.cg.config;

import com.cg.entity.Job;
import com.cg.entity.Employee;
import com.cg.projection.JobProjection;
import com.cg.projection.EmployeeProjection;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class JobsRepositoryConfig
        implements RepositoryRestConfigurer {

    @Override
    public void configureRepositoryRestConfiguration(
            RepositoryRestConfiguration config,
            CorsRegistry cors) {

        config.exposeIdsFor(
                Job.class,
                Employee.class
        );

        config.getProjectionConfiguration()
                .addProjection(JobProjection.class)
                .addProjection(EmployeeProjection.class);

        config.getExposureConfiguration()
                .forDomainType(Job.class)
                .withItemExposure((metadata, methods) ->
                        methods.disable(HttpMethod.DELETE)
                );

        config.getExposureConfiguration()
                .forDomainType(Employee.class)
                .withCollectionExposure((metadata, methods) ->
                        methods.disable(HttpMethod.POST)
                )
                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.DELETE,
                                HttpMethod.PUT
                        )
                )
                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        )
                );
    }
}