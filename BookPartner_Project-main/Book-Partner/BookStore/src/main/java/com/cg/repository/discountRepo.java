package com.cg.repository;

import com.cg.entity.discounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(
        path = "discounts",
        collectionResourceRel = "discounts"
)
public interface discountRepo extends JpaRepository<discounts, String> {

    @Query("SELECT d FROM discounts d JOIN FETCH d.store s WHERE s.stor_id = :storId")
    List<discounts> findByStoreId(@Param("storId") String storId);

    List<discounts> findByStoreIsNull();

    @Query("SELECT d FROM discounts d LEFT JOIN FETCH d.store s WHERE s.stor_id = :storId OR d.store IS NULL")
    List<discounts> findAllApplicableDiscountsForStore(@Param("storId") String storId);
}