package com.cg.projection;

import com.cg.entity.Employee;
import org.springframework.data.rest.core.config.Projection;

import java.time.LocalDateTime;

@Projection(
        name = "employeeDetails",
        types = Employee.class
)
public interface EmployeeProjection {

    String getEmpId();

    String getFname();

    String getMinit();

    String getLname();

    Short getJobId();

    Integer getJobLvl();

    String getPubId();

    LocalDateTime getHireDate();
}