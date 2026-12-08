package com.cg.handler;

import com.cg.entity.Job;
import com.cg.exception.InvalidJobRangeException;
import com.cg.repository.EmployeeRepository;

import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler(Job.class)
public class JobEventHandler {

    private final EmployeeRepository employeeRepository;

    public JobEventHandler(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @HandleBeforeCreate
    public void beforeCreate(Job job) {

        validateJob(job);
    }

    @HandleBeforeSave
    public void beforeSave(Job job) {

        validateJob(job);

        if (job.getJobId() != null) {

            boolean belowMinimum =
                    employeeRepository
                            .existsByJobIdAndJobLvlLessThan(
                                    job.getJobId(),
                                    job.getMinLvl()
                            );

            boolean aboveMaximum =
                    employeeRepository
                            .existsByJobIdAndJobLvlGreaterThan(
                                    job.getJobId(),
                                    job.getMaxLvl()
                            );

            if (belowMinimum || aboveMaximum) {

                throw new InvalidJobRangeException(
                        "Existing employee levels are outside the new job range"
                );
            }
        }
    }

    private void validateJob(Job job) {

        if (job.getJobDesc() == null ||
                job.getJobDesc().isBlank()) {

            throw new InvalidJobRangeException(
                    "Job description is required"
            );
        }

        if (job.getJobDesc().length() > 50) {

            throw new InvalidJobRangeException(
                    "Job description cannot exceed 50 characters"
            );
        }

        if (job.getMinLvl() == null ||
                job.getMaxLvl() == null) {

            throw new InvalidJobRangeException(
                    "Minimum and maximum levels are required"
            );
        }

        if (job.getMinLvl() < 10 ||
                job.getMinLvl() > 250 ||
                job.getMaxLvl() < 10 ||
                job.getMaxLvl() > 250) {

            throw new InvalidJobRangeException(
                    "Job levels must be between 10 and 250"
            );
        }

        if (job.getMinLvl() > job.getMaxLvl()) {

            throw new InvalidJobRangeException(
                    "Minimum level cannot exceed maximum level"
            );
        }
    }
}