// Defines the package in which the Author class belongs
package com.cg.entity;

// Imports JPA annotations required for database mapping
import jakarta.persistence.*;

// Marks this Java class as a JPA entity
// Hibernate will map this class to a database table
@Entity

// Specifies the actual table name in the MySQL database
@Table(name = "authors")

// Declares a public class named Author
public class Author {

    // Marks auId as the primary key of the entity
    @Id

    // Maps auId to the au_id column in the authors table
    // length = 11 specifies the maximum column length
    // nullable = false means the column cannot contain NULL
    @Column(name = "au_id", length = 11, nullable = false)

    // Stores the unique ID of an author
    // String is used because the ID contains numbers and hyphens
    private String auId;


    // Maps auLname to the au_lname column
    // Maximum length is 40 characters
    // Author's last name cannot be NULL
    @Column(name = "au_lname", length = 40, nullable = false)

    // Stores the author's last name
    private String auLname;


    // Maps auFname to the au_fname column
    // Maximum length is 20 characters
    // Author's first name cannot be NULL
    @Column(name = "au_fname", length = 20, nullable = false)

    // Stores the author's first name
    private String auFname;


    // Maps phone to the phone column
    // Maximum length is 12 characters
    // Phone number cannot be NULL
    @Column(name = "phone", length = 12, nullable = false)

    // Stores the author's phone number
    // String is used because phone numbers may contain spaces
    // UNKNOWN is the initial Java-side default value
    private String phone = "UNKNOWN";


    // Maps address to the address column
    // Maximum length is 40 characters
    // This column can contain NULL
    @Column(name = "address", length = 40)

    // Stores the author's residential address
    private String address;


    // Maps city to the city column
    // Maximum length is 20 characters
    @Column(name = "city", length = 20)

    // Stores the city where the author lives
    private String city;


    // Maps state to the state column
    // Maximum length is 2 characters
    @Column(name = "state", length = 2)

    // Stores the author's state abbreviation
    private String state;


    // Maps zip to the zip column
    // Maximum length is 5 characters
    @Column(name = "zip", length = 5)

    // Stores the author's postal code
    // String preserves leading zeros in postal codes
    private String zip;


    // Maps contract to the contract column
    // Contract cannot contain NULL
    @Column(name = "contract", nullable = false)

    // Stores the author's contract status
    // 1 represents an active contract
    // 0 represents no active contract
    private Integer contract;


    // ---------------- CONSTRUCTORS ----------------


    // Default or no-argument constructor
    // Required by JPA to create entity objects
    public Author() {

        // Hibernate can initialize the fields after object creation

    } // End of default constructor


    // Parameterized constructor
    // Used to initialize all author details during object creation
    public Author(

            String auId,       // Unique author ID
            String auLname,    // Author's last name
            String auFname,    // Author's first name
            String phone,      // Author's phone number
            String address,    // Author's address
            String city,       // Author's city
            String state,      // Author's state
            String zip,        // Author's postal code
            Integer contract   // Author's contract status

    ) {

        // Assigns the received author ID to the instance variable
        this.auId = auId;

        // Assigns the received last name to the instance variable
        this.auLname = auLname;

        // Assigns the received first name to the instance variable
        this.auFname = auFname;

        // Assigns the received phone number to the instance variable
        this.phone = phone;

        // Assigns the received address to the instance variable
        this.address = address;

        // Assigns the received city to the instance variable
        this.city = city;

        // Assigns the received state to the instance variable
        this.state = state;

        // Assigns the received postal code to the instance variable
        this.zip = zip;

        // Assigns the received contract status to the instance variable
        this.contract = contract;

    } // End of parameterized constructor


    // ---------------- GETTERS AND SETTERS ----------------


    // Getter method used to retrieve the author's ID
    public String getAuId() {

        // Returns the current author ID
        return auId;

    } // End of getAuId method


    // Setter method used to assign the author's ID
    public void setAuId(String auId) {

        // Updates the instance variable with the received value
        this.auId = auId;

    } // End of setAuId method


    // Getter method used to retrieve the author's last name
    public String getAuLname() {

        // Returns the current last name
        return auLname;

    } // End of getAuLname method


    // Setter method used to update the author's last name
    public void setAuLname(String auLname) {

        // Assigns the new last name to the instance variable
        this.auLname = auLname;

    } // End of setAuLname method


    // Getter method used to retrieve the author's first name
    public String getAuFname() {

        // Returns the current first name
        return auFname;

    } // End of getAuFname method


    // Setter method used to update the author's first name
    public void setAuFname(String auFname) {

        // Assigns the new first name to the instance variable
        this.auFname = auFname;

    } // End of setAuFname method


    // Getter method used to retrieve the author's phone number
    public String getPhone() {

        // Returns the current phone number
        return phone;

    } // End of getPhone method


    // Setter method used to update the author's phone number
    public void setPhone(String phone) {

        // Assigns the new phone number to the instance variable
        this.phone = phone;

    } // End of setPhone method


    // Getter method used to retrieve the author's address
    public String getAddress() {

        // Returns the current address
        return address;

    } // End of getAddress method


    // Setter method used to update the author's address
    public void setAddress(String address) {

        // Assigns the new address to the instance variable
        this.address = address;

    } // End of setAddress method


    // Getter method used to retrieve the author's city
    public String getCity() {

        // Returns the current city
        return city;

    } // End of getCity method


    // Setter method used to update the author's city
    public void setCity(String city) {

        // Assigns the new city to the instance variable
        this.city = city;

    } // End of setCity method


    // Getter method used to retrieve the author's state
    public String getState() {

        // Returns the current state
        return state;

    } // End of getState method


    // Setter method used to update the author's state
    public void setState(String state) {

        // Assigns the new state to the instance variable
        this.state = state;

    } // End of setState method


    // Getter method used to retrieve the author's postal code
    public String getZip() {

        // Returns the current postal code
        return zip;

    } // End of getZip method


    // Setter method used to update the author's postal code
    public void setZip(String zip) {

        // Assigns the new postal code to the instance variable
        this.zip = zip;

    } // End of setZip method


    // Getter method used to retrieve the author's contract status
    public Integer getContract() {

        // Returns the current contract status
        return contract;

    } // End of getContract method


    // Setter method used to update the author's contract status
    public void setContract(Integer contract) {

        // Assigns the new contract status to the instance variable
        this.contract = contract;

    } // End of setContract method

} // End of Author class