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

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "stor_id", "stor_id.empty", "Store ID is required.");
        if (store.getStor_id() != null && !store.getStor_id().matches("^[0-9A-Za-z]{4}$")) {
            errors.rejectValue("stor_id", "stor_id.invalid", "Store ID must be exactly 4 alphanumeric characters.");
        }

        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "stor_name", "stor_name.empty", "Store name is required.");

        if (store.getState() != null && !store.getState().isBlank() && !store.getState().matches("^[A-Za-z]{2}$")) {
            errors.rejectValue("state", "state.invalid", "State must be a 2-letter code (e.g., CA, WA, OR).");
        }

        if (store.getZip() != null && !store.getZip().isBlank() && !store.getZip().matches("^[0-9]{5}$")) {
            errors.rejectValue("zip", "zip.invalid", "Zip code must be 5 digits.");
        }
    }
}