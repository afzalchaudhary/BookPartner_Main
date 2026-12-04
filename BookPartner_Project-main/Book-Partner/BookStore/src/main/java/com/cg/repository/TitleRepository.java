package com.cg.repository;

import com.cg.entity.Title;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(collectionResourceRel = "titles", path = "titles")
public interface TitleRepository
        extends PagingAndSortingRepository<Title, String>,
        CrudRepository<Title, String> {

    List<Title> findByType(String type);

    List<Title> findByTitleIdIn(List<String> titleIds);
}