package com.cg.handler;

import com.cg.entity.stores;
import com.cg.exception.DuplicateResourceException;
import com.cg.exception.StoreNotFoundException;
import com.cg.repository.StroRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler
public class StoreEventHandler {

    private final StroRepo stroRepo;
    private final HttpServletRequest request;

    @Autowired
    public StoreEventHandler(StroRepo stroRepo, HttpServletRequest request) {
        this.stroRepo = stroRepo;
        this.request = request;
    }

    @HandleBeforeCreate
    public void handleStoreBeforeCreate(stores store) {
        normalizeStore(store);

        // Block PUT from creating a new store when ID does not exist
        if ("PUT".equalsIgnoreCase(request.getMethod())) {
            throw new StoreNotFoundException(
                    "Store not found with ID: " + store.getStorId() + ". Use POST to create a new store.");
        }

        // Block duplicate Store ID on POST
        if (store.getStorId() != null && stroRepo.existsById(store.getStorId())) {
            throw new DuplicateResourceException("Store already exists with ID: " + store.getStorId());
        }
    }

    @HandleBeforeSave
    public void handleStoreBeforeSave(stores store) {
        normalizeStore(store);
    }

    private void normalizeStore(stores store) {
        if (store.getStorId() != null) {
            store.setStorId(store.getStorId().trim());
        }
        if (store.getState() != null) {
            store.setState(store.getState().trim().toUpperCase());
        }
    }
}