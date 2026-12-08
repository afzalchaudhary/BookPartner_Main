package com.cg.handler;

import com.cg.entity.Employee;
import com.cg.entity.Job;
import com.cg.exception.InvalidJobIdException;
import com.cg.exception.InvalidJobLevelException;
import com.cg.repository.JobRepository;

import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler(Employee.class)
public class EmployeeEventHandler {

    private final JobRepository jobRepository;

    public EmployeeEventHandler(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @HandleBeforeSave
    public void beforeSave(Employee employee) {

        if (employee.getJobId() == null) {

            throw new InvalidJobIdException(
                    "Job ID is required"
            );
        }

        Job job = jobRepository
                .findById(employee.getJobId())
                .orElseThrow(() ->
                        new InvalidJobIdException(
                                "Job not found with ID: "
                                        + employee.getJobId()
                        )
                );

        if (employee.getJobLvl() == null) {

            throw new InvalidJobLevelException(
                    "Employee job level is required"
            );
        }

        if (employee.getJobLvl() < job.getMinLvl() ||
                employee.getJobLvl() > job.getMaxLvl()) {

            throw new InvalidJobLevelException(
                    "Employee job level must be between "
                            + job.getMinLvl()
                            + " and "
                            + job.getMaxLvl()
            );
        }
    }
}