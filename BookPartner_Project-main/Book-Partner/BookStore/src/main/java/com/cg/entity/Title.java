package com.cg.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Title entity — maps to the "titles" table in the pubs database.
 * Owned by: Pranali
 *
 * Relationships:
 * - One title has many RoySched rows (mapped on RoySched side)
 */
@Entity
@Table(name = "titles")
public class Title {

    // ── Primary Key ───────────────────────────────────────────────

    @Id
    @Column(name = "title_id", columnDefinition = "CHAR(10)")
    @NotBlank(message = "Title ID is required")
    @Size(max = 10, message = "Title ID must be at most 10 characters")
    private String titleId;

    // ── Columns ───────────────────────────────────────────────────

    @Column(name = "title", columnDefinition = "CHAR(80)", nullable = false)
    @NotBlank(message = "Title name is required")
    @Size(max = 80, message = "Title must be at most 80 characters")
    private String title;

    /*
     * "type" is the book category — e.g. business, mod_cook, psychology, trad_cook, UNDECIDED
     * The pubs schema stores this as CHAR(12), so we keep length = 12.
     */
    @Column(name = "type", columnDefinition = "CHAR(12)")
    @Size(max = 12, message = "Type must be at most 12 characters")
    private String type;

    @Column(name = "price")
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    private Double price;

    @Column(name = "advance")
    @DecimalMin(value = "0.0", message = "Advance cannot be negative")
    private Double advance;

    @Column(name = "royalty")
    @Min(value = 0, message = "Royalty cannot be negative")
    @Max(value = 100, message = "Royalty percentage cannot exceed 100")
    private Integer royalty;

    @Column(name = "ytd_sales")
    @Min(value = 0, message = "YTD sales cannot be negative")
    private Integer ytdSales;

    @Column(name = "notes", columnDefinition = "CHAR(200)")
    @Size(max = 200, message = "Notes must be at most 200 characters")
    private String notes;

    @NotNull(message = "Publication date is required")
    @Column(name = "pubdate")
    private LocalDateTime pubdate;

    // TODO: Add pubId mapping once Aiven column type/length and DTO/projection expectations are confirmed.

    // ── Getters ──────────────────────────────────────────────────

    public String getTitleId() {
        return titleId;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public Double getPrice() {
        return price;
    }

    public Double getAdvance() {
        return advance;
    }

    public Integer getRoyalty() {
        return royalty;
    }

    public Integer getYtdSales() {
        return ytdSales;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getPubdate() {
        return pubdate;
    }

    // ── Setters ──────────────────────────────────────────────────

    public void setTitleId(String titleId) {
        this.titleId = titleId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setAdvance(Double advance) {
        this.advance = advance;
    }

    public void setRoyalty(Integer royalty) {
        this.royalty = royalty;
    }

    public void setYtdSales(Integer ytdSales) {
        this.ytdSales = ytdSales;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setPubdate(LocalDateTime pubdate) {
        this.pubdate = pubdate;
    }
}