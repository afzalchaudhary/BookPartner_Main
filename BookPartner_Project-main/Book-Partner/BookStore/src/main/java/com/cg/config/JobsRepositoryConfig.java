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

        // Expose IDs in API responses
        config.exposeIdsFor(Job.class, Employee.class);

        // Register projections
        config.getProjectionConfiguration()
                .addProjection(JobProjection.class);

        config.getProjectionConfiguration()
                .addProjection(EmployeeProjection.class);

        // Jobs API configuration
        config.getExposureConfiguration()
                .forDomainType(Job.class)

                // Prevent PUT from creating a new Job
                .disablePutForCreation()

                // Collection: Allow GET and POST
                .withCollectionExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                // Individual Job: Allow GET and PUT
                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ));

        // Employees API configuration - Read Only
        config.getExposureConfiguration()
                .forDomainType(Employee.class)

                .disablePutForCreation()

                .withCollectionExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                .withItemExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ))

                .withAssociationExposure((metadata, methods) ->
                        methods.disable(
                                HttpMethod.POST,
                                HttpMethod.PUT,
                                HttpMethod.PATCH,
                                HttpMethod.DELETE
                        ));
    }
}