package com.cg.repository;

import com.cg.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(
        collectionResourceRel = "employees",
        path = "employees"
)
public interface EmployeeRepository
        extends JpaRepository<Employee, String> {

    List<Employee> findByJobId(
            @Param("jobId") Short jobId
    );

    @RestResource(exported = false)
    long countByJobId(Short jobId);

    @RestResource(exported = false)
    boolean existsByJobIdAndJobLvlLessThan(
            Short jobId, Integer jobLvl
    );

    @RestResource(exported = false)
    boolean existsByJobIdAndJobLvlGreaterThan(
            Short jobId, Integer jobLvl
    );
}