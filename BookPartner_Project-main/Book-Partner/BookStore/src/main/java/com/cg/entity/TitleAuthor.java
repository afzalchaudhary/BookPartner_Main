// Defines the entity package
package com.cg.entity;

// Imports JPA annotations
import jakarta.persistence.*;

// Marks this class as a JPA entity
@Entity

// Maps the entity to the titleauthor table
@Table(name = "titleauthor")
public class TitleAuthor {

    // Defines the composite primary key
    @EmbeddedId
    private TitleAuthorId id;

    // Maps the author order column
    @Column(name = "au_ord")
    private Byte auOrd;

    // Maps the royalty percentage column
    @Column(name = "royaltyper")
    private Integer royaltyPer;

    // Establishes a relationship with the Title entity
    @ManyToOne(fetch = FetchType.LAZY)

    // Uses the existing title_id column without modifying it
    @JoinColumn(
            name = "title_id",
            referencedColumnName = "title_id",
            insertable = false,
            updatable = false
    )
    private Title title;

    // Defines the default constructor required by JPA
    public TitleAuthor() {
    }

    // Defines the parameterized constructor
    public TitleAuthor(
            TitleAuthorId id,
            Byte auOrd,
            Integer royaltyPer) {

        // Initializes the composite primary key
        this.id = id;

        // Initializes the author order
        this.auOrd = auOrd;

        // Initializes the royalty percentage
        this.royaltyPer = royaltyPer;
    }

    // Returns the composite primary key
    public TitleAuthorId getId() {
        return id;
    }

    // Updates the composite primary key
    public void setId(TitleAuthorId id) {
        this.id = id;
    }

    // Returns the author order
    public Byte getAuOrd() {
        return auOrd;
    }

    // Updates the author order
    public void setAuOrd(Byte auOrd) {
        this.auOrd = auOrd;
    }

    // Returns the royalty percentage
    public Integer getRoyaltyPer() {
        return royaltyPer;
    }

    // Updates the royalty percentage
    public void setRoyaltyPer(Integer royaltyPer) {
        this.royaltyPer = royaltyPer;
    }

    // Returns the associated book
    public Title getTitle() {
        return title;
    }

} // End of TitleAuthor class