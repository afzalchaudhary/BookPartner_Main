// Defines the entity package
package com.cg.entity;

// Imports JPA annotations
import jakarta.persistence.*;

// Registers this class as a JPA entity
@Entity

// Maps the entity to the authors table
@Table(name = "authors")
public class Author {

    // Defines the primary key
    @Id

    // Maps the author ID with a fixed length of 11
    @Column(name = "au_id", length = 11,
            nullable = false, columnDefinition = "CHAR(11)")
    private String auId;

    // Maps the last name with a maximum length of 60
    @Column(name = "au_lname", length = 60, nullable = false)
    private String auLname;

    // Maps the first name with a maximum length of 60
    @Column(name = "au_fname", length = 60, nullable = false)
    private String auFname;

    // Maps the optional phone number with a maximum length of 25
    @Column(name = "phone", length = 25)
    private String phone;

    // Maps the optional address with a maximum length of 100
    @Column(name = "address", length = 100)
    private String address;

    // Maps the optional city with a maximum length of 50
    @Column(name = "city", length = 50)
    private String city;

    // Maps the optional state with a maximum length of 20
    @Column(name = "state", length = 20)
    private String state;

    // Maps the ZIP column with a database length of 15
    // The database CHECK constraint requires exactly five digits
    @Column(name = "zip", length = 15)
    private String zip;

    // Maps the mandatory integer contract value
    @Column(name = "contract", nullable = false)
    private Integer contract;

    // Default constructor required by JPA
    public Author() {
    }

    // Parameterized constructor for initializing author details
    public Author(
            String auId,       // Author ID
            String auLname,    // Last name
            String auFname,    // First name
            String phone,      // Phone number
            String address,    // Address
            String city,       // City
            String state,      // State
            String zip,        // ZIP code
            Integer contract   // Contract value
    ) {

        // Initializes the author ID
        this.auId = auId;

        // Initializes the last name
        this.auLname = auLname;

        // Initializes the first name
        this.auFname = auFname;

        // Initializes the phone number
        this.phone = phone;

        // Initializes the address
        this.address = address;

        // Initializes the city
        this.city = city;

        // Initializes the state
        this.state = state;

        // Initializes the ZIP code
        this.zip = zip;

        // Initializes the contract value
        this.contract = contract;
    }

    // Returns the author ID
    public String getAuId() {
        return auId;
    }

    // Sets the author ID
    public void setAuId(String auId) {
        this.auId = auId;
    }

    // Returns the last name
    public String getAuLname() {
        return auLname;
    }

    // Sets the last name
    public void setAuLname(String auLname) {
        this.auLname = auLname;
    }

    // Returns the first name
    public String getAuFname() {
        return auFname;
    }

    // Sets the first name
    public void setAuFname(String auFname) {
        this.auFname = auFname;
    }

    // Returns the phone number
    public String getPhone() {
        return phone;
    }

    // Sets the phone number
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Returns the address
    public String getAddress() {
        return address;
    }

    // Sets the address
    public void setAddress(String address) {
        this.address = address;
    }

    // Returns the city
    public String getCity() {
        return city;
    }

    // Sets the city
    public void setCity(String city) {
        this.city = city;
    }

    // Returns the state
    public String getState() {
        return state;
    }

    // Sets the state
    public void setState(String state) {
        this.state = state;
    }

    // Returns the ZIP code
    public String getZip() {
        return zip;
    }

    // Sets the ZIP code
    public void setZip(String zip) {
        this.zip = zip;
    }

    // Returns the contract value
    public Integer getContract() {
        return contract;
    }

    // Sets the contract value
    public void setContract(Integer contract) {
        this.contract = contract;
    }

} // End of Author class