// Defines the projection package
package com.cg.projection;

// Imports the Author entity
import com.cg.entity.Author;

// Imports the Spring Data REST projection annotation
import org.springframework.data.rest.core.config.Projection;

// Defines a projection for the Author entity
@Projection(name = "authorDetails", types = Author.class)
public interface AuthorProjection {

    // Returns the author ID
    String getAuId();

    // Returns the author's first name
    String getAuFname();

    // Returns the author's last name
    String getAuLname();

    // Returns the author's phone number
    String getPhone();

    // Returns the author's address
    String getAddress();

    // Returns the author's city
    String getCity();

    // Returns the author's state
    String getState();

    // Returns the author's ZIP code
    String getZip();

    // Returns the author's contract status
    Integer getContract();

} // End of AuthorProjection interface
