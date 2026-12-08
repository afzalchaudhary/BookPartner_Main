// Defines the package in which the validator belongs
package com.cg.handler;

// Imports the Author entity for validation
import com.cg.entity.Author;

// Imports the annotation used to register a Spring component
import org.springframework.stereotype.Component;

// Imports the interface used to store validation errors
import org.springframework.validation.Errors;

// Imports Spring's Validator interface
import org.springframework.validation.Validator;

// Registers this class as a Spring-managed bean
@Component

// Implements the Validator interface to perform custom validation
public class AuthorValidator implements Validator {


    // ---------------- SUPPORTS METHOD ----------------


    // Overrides the supports method of the Validator interface
    @Override

    // Checks whether the given class is supported by this validator
    public boolean supports(Class<?> clazz) {

        // Returns true only for Author and its subclasses
        return Author.class.isAssignableFrom(clazz);

    } // End of supports method


    // ---------------- VALIDATE METHOD ----------------


    // Overrides the validate method of the Validator interface
    @Override

    // Receives the object to validate and the error container
    public void validate(Object target, Errors errors) {

        // Converts the received Object into an Author object
        Author author = (Author) target;


        // STEP 1: VALIDATE AUTHOR ID


        // Checks whether the author ID is null or blank
        if (author.getAuId() == null ||
                author.getAuId().isBlank()) {

            // Registers an error for a missing author ID
            errors.rejectValue(
                    "auId",
                    "author.id.required",
                    "Author ID cannot be empty"
            );

            // Checks whether the author ID follows the required format
        } else if (!author.getAuId()
                .matches("[0-9]{3}-[0-9]{2}-[0-9]{4}")) {

            // Registers an error for an invalid author ID
            errors.rejectValue(
                    "auId",
                    "author.id.invalid",
                    "Author ID must follow XXX-XX-XXXX format"
            );

        } // End of author ID validation


        // STEP 2: VALIDATE FIRST NAME


        // Checks whether the first name is null or blank
        if (author.getAuFname() == null ||
                author.getAuFname().isBlank()) {

            // Registers an error for a missing first name
            errors.rejectValue(
                    "auFname",
                    "author.firstname.required",
                    "First name cannot be empty"
            );

            // Checks whether the first name exceeds 20 characters
        } else if (author.getAuFname().length() > 20) {

            // Registers an error for excessive first name length
            errors.rejectValue(
                    "auFname",
                    "author.firstname.length",
                    "First name cannot exceed 20 characters"
            );

        } // End of first name validation


        // STEP 3: VALIDATE LAST NAME


        // Checks whether the last name is null or blank
        if (author.getAuLname() == null ||
                author.getAuLname().isBlank()) {

            // Registers an error for a missing last name
            errors.rejectValue(
                    "auLname",
                    "author.lastname.required",
                    "Last name cannot be empty"
            );

            // Checks whether the last name exceeds 40 characters
        } else if (author.getAuLname().length() > 40) {

            // Registers an error for excessive last name length
            errors.rejectValue(
                    "auLname",
                    "author.lastname.length",
                    "Last name cannot exceed 40 characters"
            );

        } // End of last name validation


        // STEP 4: VALIDATE PHONE NUMBER


        // Checks whether the phone number is null or blank
        if (author.getPhone() == null ||
                author.getPhone().isBlank()) {

            // Registers an error for a missing phone number
            errors.rejectValue(
                    "phone",
                    "author.phone.required",
                    "Phone number cannot be empty"
            );

            // Checks whether the phone number exceeds 12 characters
        } else if (author.getPhone().length() > 12) {

            // Registers an error for excessive phone number length
            errors.rejectValue(
                    "phone",
                    "author.phone.length",
                    "Phone number cannot exceed 12 characters"
            );

        } // End of phone validation


        // STEP 5: VALIDATE ADDRESS


        // Checks whether the optional address exceeds 40 characters
        if (author.getAddress() != null &&
                author.getAddress().length() > 40) {

            // Registers an error for excessive address length
            errors.rejectValue(
                    "address",
                    "author.address.length",
                    "Address cannot exceed 40 characters"
            );

        } // End of address validation


        // STEP 6: VALIDATE CITY


        // Checks whether the optional city exceeds 20 characters
        if (author.getCity() != null &&
                author.getCity().length() > 20) {

            // Registers an error for excessive city length
            errors.rejectValue(
                    "city",
                    "author.city.length",
                    "City cannot exceed 20 characters"
            );

        } // End of city validation


        // STEP 7: VALIDATE STATE


        // Checks whether the optional state exceeds 2 characters
        if (author.getState() != null &&
                author.getState().length() > 2) {

            // Registers an error for excessive state length
            errors.rejectValue(
                    "state",
                    "author.state.length",
                    "State cannot exceed 2 characters"
            );

        } // End of state validation


        // STEP 8: VALIDATE ZIP CODE


        // Checks whether the optional ZIP code exceeds 5 characters
        if (author.getZip() != null &&
                author.getZip().length() > 5) {

            // Registers an error for excessive ZIP code length
            errors.rejectValue(
                    "zip",
                    "author.zip.length",
                    "ZIP code cannot exceed 5 characters"
            );

        } // End of ZIP code validation


        // STEP 9: VALIDATE CONTRACT


        // Checks whether the contract value is null
        if (author.getContract() == null) {

            // Registers an error for a missing contract value
            errors.rejectValue(
                    "contract",
                    "author.contract.required",
                    "Contract value is required"
            );

            // Checks whether the contract value is neither 0 nor 1
        } else if (author.getContract() != 0 &&
                author.getContract() != 1) {

            // Registers an error for an invalid contract value
            errors.rejectValue(
                    "contract",
                    "author.contract.invalid",
                    "Contract must be either 0 or 1"
            );

        } // End of contract validation

    } // End of validate method

} // End of AuthorValidator class

