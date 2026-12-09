// Defines the entity package
package com.cg.entity;

// Imports the date and time data type
import java.time.LocalDateTime;
import jakarta.validation.constraints.Digits;
// Imports JPA annotations
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Imports validation annotations
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Registers this class as a JPA entity
@Entity

// Maps this entity to the titles database table
@Table(name = "titles")
public class Title {

    // Defines the primary key
    @Id

    // Maps the title_id column with its actual length
    @Column(name = "title_id", length = 20, nullable = false)

    // Ensures the title ID is not empty
    @NotBlank(message = "Title ID is required")

    // Restricts the ID to 20 characters
    @Size(max = 20, message = "Title ID must be at most 20 characters")
    private String titleId;

    // Maps the title name column
    @Column(name = "title", length = 150, nullable = false)

    // Ensures the title name is provided
    @NotBlank(message = "Title name is required")

    // Restricts the title name to 150 characters
    @Size(max = 150, message = "Title must be at most 150 characters")
    private String title;

    // Maps the book category column
    @Column(name = "type", length = 30, nullable = false)

    // Ensures the category is provided
    @NotBlank(message = "Type is required")

    // Restricts the category to 30 characters
    @Size(max = 30, message = "Type must be at most 30 characters")
    private String type;

    // Maps the optional publisher foreign key column
    @Column(name = "pub_id", columnDefinition = "CHAR(4)")

    // Validates the publisher ID length when provided
    @Size(min = 4, max = 4, message = "Publisher ID must be 4 characters")
    private String pubId;

    // Maps the book price column
    @Column(name = "price")

    // Prevents negative prices
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    private Double price;

    // Maps the advance payment column
    @Column(name = "advance")

    // Prevents negative advance payments
    @DecimalMin(value = "0.0", message = "Advance cannot be negative")

    private Double advance;

    // Maps the royalty percentage column
    @Column(name = "royalty")

    // Prevents negative royalty percentages
    @Min(value = 0, message = "Royalty cannot be negative")

    // Restricts royalty to 100 percent
    @Max(value = 100, message = "Royalty percentage cannot exceed 100")
    private Integer royalty;

    // Maps the year-to-date sales column
    @Column(name = "ytd_sales")

    // Prevents negative sales values
    @Min(value = 0, message = "YTD sales cannot be negative")
    private Integer ytdSales;

    // Maps the optional notes column
    @Column(name = "notes", length = 500)

    // Restricts notes to 500 characters
    @Size(max = 500, message = "Notes must be at most 500 characters")
    private String notes;

    // Ensures the publication date is provided
    @NotNull(message = "Publication date is required")

    // Maps the publication date column
    @Column(name = "pubdate", nullable = false)
    private LocalDateTime pubdate;

    // Returns the title ID
    public String getTitleId() {
        return titleId;
    }

    // Returns the title name
    public String getTitle() {
        return title;
    }

    // Returns the book category
    public String getType() {
        return type;
    }

    // Returns the publisher ID
    public String getPubId() {
        return pubId;
    }

    // Returns the book price
    public Double getPrice() {
        return price;
    }

    // Returns the advance payment
    public Double getAdvance() {
        return advance;
    }

    // Returns the royalty percentage
    public Integer getRoyalty() {
        return royalty;
    }

    // Returns the year-to-date sales
    public Integer getYtdSales() {
        return ytdSales;
    }

    // Returns the notes
    public String getNotes() {
        return notes;
    }

    // Returns the publication date
    public LocalDateTime getPubdate() {
        return pubdate;
    }

    // Updates the title ID
    public void setTitleId(String titleId) {
        this.titleId = titleId;
    }

    // Updates the title name
    public void setTitle(String title) {
        this.title = title;
    }

    // Updates the book category
    public void setType(String type) {
        this.type = type;
    }

    // Updates the publisher ID
    public void setPubId(String pubId) {
        this.pubId = pubId;
    }

    // Updates the book price
    public void setPrice(Double price) {
        this.price = price;
    }

    // Updates the advance payment
    public void setAdvance(Double advance) {
        this.advance = advance;
    }

    // Updates the royalty percentage
    public void setRoyalty(Integer royalty) {
        this.royalty = royalty;
    }

    // Updates the year-to-date sales
    public void setYtdSales(Integer ytdSales) {
        this.ytdSales = ytdSales;
    }

    // Updates the notes
    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Updates the publication date
    public void setPubdate(LocalDateTime pubdate) {
        this.pubdate = pubdate;
    }
}