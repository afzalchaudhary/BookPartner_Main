// Defines the handler package
package com.cg.handler;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Spring component annotation
import org.springframework.stereotype.Component;

// Imports the validation error container
import org.springframework.validation.Errors;

// Imports the Validator interface
import org.springframework.validation.Validator;

// Registers this class as a Spring component
@Component
public class AuthorValidator implements Validator {

    // Checks whether this validator supports the given class
    @Override
    public boolean supports(Class<?> clazz) {

        // Supports only Author and its subclasses
        return Author.class.isAssignableFrom(clazz);
    }

    // Validates the received author details
    @Override
    public void validate(Object target, Errors errors) {

        // Converts the received object into an Author
        Author author = (Author) target;

        // STEP 1: VALIDATE AUTHOR ID

        // Checks whether the author ID is missing
        if (author.getAuId() == null ||
                author.getAuId().isBlank()) {

            // Registers a missing ID error
            errors.rejectValue(
                    "auId",
                    "author.id.required",
                    "Author ID cannot be empty"
            );

            // Checks whether the ID follows the required format
        } else if (!author.getAuId()
                .matches("[0-9]{3}-[0-9]{2}-[0-9]{4}")) {

            // Registers an invalid ID format error
            errors.rejectValue(
                    "auId",
                    "author.id.invalid",
                    "Author ID must follow XXX-XX-XXXX format"
            );
        }

        // STEP 2: VALIDATE FIRST NAME

        // Checks whether the first name is missing
        if (author.getAuFname() == null ||
                author.getAuFname().isBlank()) {

            // Registers a missing first name error
            errors.rejectValue(
                    "auFname",
                    "author.firstname.required",
                    "First name cannot be empty"
            );

            // Checks the maximum first name length
        } else if (author.getAuFname().length() > 60) {

            // Registers a first name length error
            errors.rejectValue(
                    "auFname",
                    "author.firstname.length",
                    "First name cannot exceed 60 characters"
            );
        }

        // STEP 3: VALIDATE LAST NAME

        // Checks whether the last name is missing
        if (author.getAuLname() == null ||
                author.getAuLname().isBlank()) {

            // Registers a missing last name error
            errors.rejectValue(
                    "auLname",
                    "author.lastname.required",
                    "Last name cannot be empty"
            );

            // Checks the maximum last name length
        } else if (author.getAuLname().length() > 60) {

            // Registers a last name length error
            errors.rejectValue(
                    "auLname",
                    "author.lastname.length",
                    "Last name cannot exceed 60 characters"
            );
        }

        // STEP 4: VALIDATE PHONE NUMBER

        // Phone is optional but cannot exceed 25 characters
        if (author.getPhone() != null &&
                author.getPhone().length() > 25) {

            // Registers a phone length error
            errors.rejectValue(
                    "phone",
                    "author.phone.length",
                    "Phone number cannot exceed 25 characters"
            );
        }

        // STEP 5: VALIDATE ADDRESS

        // Checks the maximum optional address length
        if (author.getAddress() != null &&
                author.getAddress().length() > 100) {

            // Registers an address length error
            errors.rejectValue(
                    "address",
                    "author.address.length",
                    "Address cannot exceed 100 characters"
            );
        }

        // STEP 6: VALIDATE CITY

        // Checks the maximum optional city length
        if (author.getCity() != null &&
                author.getCity().length() > 50) {

            // Registers a city length error
            errors.rejectValue(
                    "city",
                    "author.city.length",
                    "City cannot exceed 50 characters"
            );
        }

        // STEP 7: VALIDATE STATE

        // Checks the maximum optional state length
        if (author.getState() != null &&
                author.getState().length() > 20) {

            // Registers a state length error
            errors.rejectValue(
                    "state",
                    "author.state.length",
                    "State cannot exceed 20 characters"
            );
        }

        // STEP 8: VALIDATE ZIP CODE

        // Checks whether a provided ZIP contains exactly five digits
        if (author.getZip() != null &&
                !author.getZip().matches("[0-9]{5}")) {

            // Registers an invalid ZIP format error
            errors.rejectValue(
                    "zip",
                    "author.zip.invalid",
                    "ZIP code must contain exactly 5 digits"
            );
        }

        // STEP 9: VALIDATE CONTRACT

        // Checks whether the mandatory contract value is missing
        if (author.getContract() == null) {

            // Registers a missing contract error
            errors.rejectValue(
                    "contract",
                    "author.contract.required",
                    "Contract value is required"
            );
        }

    } // End of validate method

} // End of AuthorValidator class