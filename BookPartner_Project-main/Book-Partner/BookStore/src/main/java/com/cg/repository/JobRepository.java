package com.cg.repository;

import com.cg.entity.Job;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(
        collectionResourceRel = "jobs",
        path = "jobs"
)
public interface JobRepository extends
        CrudRepository<Job, Short>,
        PagingAndSortingRepository<Job, Short> {

    List<Job> findByJobDescContainingIgnoreCase(
            @Param("jobDesc") String jobDesc
    );
}