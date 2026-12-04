// Defines the package in which this class belongs
package com.cg.entity;

// Imports the annotation used for composite key classes
import jakarta.persistence.Embeddable;

// Imports the annotation used to map database columns
import jakarta.persistence.Column;

// Imports Serializable to support serialization of the composite key
import java.io.Serializable;

// Imports Objects to implement equals() and hashCode()
import java.util.Objects;

// Marks this class as an embeddable component
// Its fields will become part of another entity
@Embeddable

// Declares the composite primary key class
// Serializable is required for a JPA composite primary key
public class TitleAuthorId implements Serializable {

    // Defines the serialization version of this class
    private static final long serialVersionUID = 1L;

    // Maps auId to the au_id database column
    // The column cannot contain NULL
    @Column(name = "au_id", length = 11, nullable = false)

    // Stores the unique ID of an author
    private String auId;

    // Maps titleId to the title_id database column
    // The column cannot contain NULL
    // Maps the book ID to the VARCHAR(10) database column
    @Column(name = "title_id", length = 10, nullable = false)

    // Stores the unique ID of a book
    private String titleId;

    // Default constructor required by JPA
    public TitleAuthorId() {

    } // End of default constructor

    // Parameterized constructor to initialize both IDs
    public TitleAuthorId(String auId, String titleId) {

        // Assigns the received author ID
        this.auId = auId;

        // Assigns the received book ID
        this.titleId = titleId;

    } // End of parameterized constructor

    // Getter method for the author ID
    public String getAuId() {

        // Returns the author ID
        return auId;

    } // End of getAuId method

    // Setter method for the author ID
    public void setAuId(String auId) {

        // Updates the author ID
        this.auId = auId;

    } // End of setAuId method

    // Getter method for the book ID
    public String getTitleId() {

        // Returns the book ID
        return titleId;

    } // End of getTitleId method

    // Setter method for the book ID
    public void setTitleId(String titleId) {

        // Updates the book ID
        this.titleId = titleId;

    } // End of setTitleId method

    // Overrides the equals() method inherited from Object
    @Override

    // Compares two composite primary key objects
    public boolean equals(Object obj) {

        // Checks whether both references point to the same object
        if (this == obj) {

            // Returns true because both objects are identical
            return true;

        } // End of if block

        // Checks whether the received object is null
        // Also checks whether both objects belong to the same class
        if (obj == null || getClass() != obj.getClass()) {

            // Returns false if the objects cannot be equal
            return false;

        } // End of if block

        // Converts the Object reference into TitleAuthorId
        TitleAuthorId that = (TitleAuthorId) obj;

        // Compares the author IDs and book IDs
        // Both values must match for the keys to be equal
        return Objects.equals(auId, that.auId)
                && Objects.equals(titleId, that.titleId);

    } // End of equals method

    // Overrides the hashCode() method inherited from Object
    @Override

    // Generates a hash code for the composite primary key
    public int hashCode() {

        // Calculates the hash code using both primary key fields
        return Objects.hash(auId, titleId);

    } // End of hashCode method

} // End of TitleAuthorId class