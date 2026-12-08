package com.cg.handler;

import com.cg.entity.stores;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

@Component
public class StoreValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return stores.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        stores store = (stores) target;

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "storId", "storId.empty", "Store ID is required");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "storName", "storName.empty", "Store name is required");

        if (store.getStorId() != null && store.getStorId().trim().length() != 4) {
            errors.rejectValue("storId", "storId.length", "Store ID must be exactly 4 characters");
        }

        if (store.getState() != null && !store.getState().isBlank() && store.getState().trim().length() != 2) {
            errors.rejectValue("state", "state.length", "State must be a 2-letter code");
        }

        if (store.getZip() != null && !store.getZip().isBlank() && !store.getZip().trim().matches("\\d{5}")) {
            errors.rejectValue("zip", "zip.invalid", "ZIP code must be 5 digits");
        }
    }
}