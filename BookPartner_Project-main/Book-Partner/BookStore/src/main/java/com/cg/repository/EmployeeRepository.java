// Defines the repository package
package com.cg.repository;

// Imports the Employee entity
import com.cg.entity.Employee;

// Imports JpaRepository for database operations
import org.springframework.data.jpa.repository.JpaRepository;

// Imports the parameter annotation
import org.springframework.data.repository.query.Param;

// Imports the REST repository annotation
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Imports the REST resource configuration annotation
import org.springframework.data.rest.core.annotation.RestResource;

// Imports List to return multiple employees
import java.util.List;

// Exposes the Employee repository through REST APIs
@RepositoryRestResource(
        collectionResourceRel = "employees",
        path = "employees"
)

// Defines the Employee repository
public interface EmployeeRepository
        extends JpaRepository<Employee, String> {

    // POOJA: Retrieves employees belonging to a particular job
    List<Employee> findByJobId(
            @Param("jobId") Short jobId
    );

    // AFZAL: Retrieves employees belonging to a publisher
    List<Employee> findByPubId(
            @Param("pubId") String pubId
    );

    // AFZAL: Retrieves employees by their last name
    List<Employee> findByLname(
            @Param("lname") String lname
    );

    // POOJA: Prevents this internal method from being exposed
    @RestResource(exported = false)

    // Counts employees belonging to a particular job
    long countByJobId(Short jobId);

    // POOJA: Prevents this internal validation method from being exposed
    @RestResource(exported = false)

    // Checks whether an employee's job level is below the specified level
    boolean existsByJobIdAndJobLvlLessThan(
            Short jobId, Integer jobLvl
    );

    // POOJA: Prevents this internal validation method from being exposed
    @RestResource(exported = false)

    // Checks whether an employee's job level is above the specified level
    boolean existsByJobIdAndJobLvlGreaterThan(
            Short jobId, Integer jobLvl
    );

} // End of EmployeeRepository