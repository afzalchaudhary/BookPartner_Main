package com.cg.handler;

import com.cg.entity.discounts;
import com.cg.entity.stores;
import com.cg.exception.StoreNotFoundException;
import com.cg.repository.StroRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

@Component
@RepositoryEventHandler
public class StoreEventHandler {

    private final StroRepo stroRepo;

    @Autowired
    public StoreEventHandler(StroRepo stroRepo) {
        this.stroRepo = stroRepo;
    }

    @HandleBeforeCreate
    @HandleBeforeSave
    public void handleStoreBeforeSave(stores store) {
        if (store.getStor_id() != null) {
            store.setStor_id(store.getStor_id().trim());
        }
        if (store.getState() != null) {
            store.setState(store.getState().trim().toUpperCase());
        }
    }

    @HandleBeforeCreate
    @HandleBeforeSave
    public void handleDiscountBeforeSave(discounts discount) {
        if (discount.getStore() != null && discount.getStore().getStor_id() != null) {
            String storId = discount.getStore().getStor_id();
            stores existingStore = stroRepo.findById(storId)
                    .orElseThrow(() -> new StoreNotFoundException("Store not found with ID: " + storId));
            discount.setStore(existingStore);
        }
    }
}