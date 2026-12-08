package com.cg.repository;

import com.cg.entity.stores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(
        path = "stores",
        collectionResourceRel = "stores"
)
public interface StroRepo extends JpaRepository<stores, String> {

    List<stores> findByCity(@Param("city") String city);

    List<stores> findByState(@Param("state") String state);

    List<stores> findByStorNameContainingIgnoreCase(@Param("name") String storName);
}