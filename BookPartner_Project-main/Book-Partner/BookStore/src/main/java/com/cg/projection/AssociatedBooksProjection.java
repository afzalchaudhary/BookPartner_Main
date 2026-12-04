// Defines the projection package
package com.cg.projection;

// Imports the TitleAuthor entity
import com.cg.entity.TitleAuthor;

// Imports the projection annotation
import org.springframework.data.rest.core.config.Projection;

// Imports the annotation used to access related properties
import org.springframework.beans.factory.annotation.Value;

// Imports the publication date datatype
import java.time.LocalDateTime;

// Defines the projection for associated books
@Projection(
        name = "associatedBooks",
        types = TitleAuthor.class
)
public interface AssociatedBooksProjection {

    // Retrieves the author ID from the composite key
    @Value("#{target.id.auId}")
    String getAuId();

    // Retrieves the book ID from the composite key
    @Value("#{target.id.titleId}")
    String getTitleId();

    // Retrieves the book name from the Title entity
    @Value("#{target.title.title}")
    String getTitle();

    // Retrieves the book category
    @Value("#{target.title.type}")
    String getType();

    // Retrieves the book price
    @Value("#{target.title.price}")
    Double getPrice();

    // Retrieves the publication date
    @Value("#{target.title.pubdate}")
    LocalDateTime getPubdate();

    // Retrieves the author order
    Byte getAuOrd();

    // Retrieves the royalty percentage
    Integer getRoyaltyPer();

} // End of projection interface