package com.cg.repository;

import com.cg.entity.discounts;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(
        path = "discounts",
        collectionResourceRel = "discounts"
)
public interface discountRepo extends JpaRepository<discounts, String> {

    // Derived join query for store-specific discounts
    @EntityGraph(attributePaths = {"store"})
    List<discounts> findByStore_StorId(@Param("storId") String storId);

    // Derived query for global discounts (stor_id IS NULL)
    List<discounts> findByStoreIsNull();

    // Derived join query for both store-specific and global discounts
    @EntityGraph(attributePaths = {"store"})
    List<discounts> findByStore_StorIdOrStoreIsNull(@Param("storId") String storId);
}