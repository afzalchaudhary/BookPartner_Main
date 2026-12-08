package com.cg.projection;

import com.cg.entity.Job;
import org.springframework.data.rest.core.config.Projection;

@Projection(
        name = "jobDetails",
        types = Job.class
)
public interface JobProjection {

    Short getJobId();

    String getJobDesc();

    Integer getMinLvl();

    Integer getMaxLvl();
}