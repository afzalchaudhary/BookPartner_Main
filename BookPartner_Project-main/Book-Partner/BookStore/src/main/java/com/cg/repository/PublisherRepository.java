
package com.cg.repository;

import com.cg.entity.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(
        path = "publishers",
        collectionResourceRel = "publishers"
)
public interface PublisherRepository
        extends JpaRepository<Publisher, String> {

    boolean existsByPubId(String pubId);
}
