
package com.cg.repository;

import com.cg.entity.PublisherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublisherRepository
        extends JpaRepository<PublisherEntity, String> {

}
