package com.cg.handler;

import com.cg.exception.PublisherCreationNotAllowedException;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.cg.entity.Publisher;
import com.cg.exception.InvalidPublisherIdException;
import com.cg.repository.PublisherRepository;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
@RepositoryEventHandler(Publisher.class)
public class PublisherEventHandler {

    private final PublisherRepository publisherRepository;

    public PublisherEventHandler(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    @HandleBeforeCreate
    public void validatePublisher(Publisher publisher) {

        ServletRequestAttributes attributes =
                (ServletRequestAttributes)
                        RequestContextHolder.getRequestAttributes();

        if (attributes != null &&
                "PUT".equalsIgnoreCase(
                        attributes.getRequest().getMethod())) {

            throw new PublisherCreationNotAllowedException(
                    "PUT cannot create a new Publisher. Use POST instead."
            );
        }

        if (publisherRepository.existsById(publisher.getPubId())) {
            throw new InvalidPublisherIdException(
                    "Publisher ID already exists: " + publisher.getPubId()
            );
        }
    }

}