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

        if (store.getStorId() != null && !store.getStorId().trim().matches("[A-Za-z0-9]{4}")) {
            errors.rejectValue("storId", "storId.invalid", "Store ID must contain exactly 4 alphanumeric characters");
        }

        if (store.getState() != null && !store.getState().isBlank()
                && !store.getState().trim().matches("[A-Za-z]{2}")) {
            errors.rejectValue("state", "state.invalid", "State must contain exactly 2 alphabetic characters");
        }

        if (store.getZip() != null && !store.getZip().isBlank()
                && !store.getZip().trim().matches("\\d{5}")) {
            errors.rejectValue("zip", "zip.invalid", "ZIP code must be 5 digits");
        }
    }
}