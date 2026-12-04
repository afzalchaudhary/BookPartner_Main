package com.cg.repository;

import com.cg.entity.stores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(path = "stores", collectionResourceRel = "stores")
public interface StroRepo extends JpaRepository<stores, String> {
}