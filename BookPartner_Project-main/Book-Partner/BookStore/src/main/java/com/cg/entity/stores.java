package com.cg.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "stores")
public class stores {

    @Id
    @Column(name = "stor_id", length = 4, nullable = false)
    @JsonProperty("stor_id")
    private String storId;

    @Column(name = "stor_name", length = 40)
    @JsonProperty("stor_name")
    private String storName;

    @Column(name = "stor_address", length = 40)
    @JsonProperty("stor_address")
    private String storAddress;

    @Column(name = "city", length = 20)
    private String city;

    @Column(name = "state", length = 2)
    private String state;

    @Column(name = "zip", length = 5)
    private String zip;

    @OneToMany(mappedBy = "store")
    private List<discounts> discounts;

    public stores() {}

    public String getStorId() { return storId; }
    public void setStorId(String storId) { this.storId = storId; }

    public String getStorName() { return storName; }
    public void setStorName(String storName) { this.storName = storName; }

    public String getStorAddress() { return storAddress; }
    public void setStorAddress(String storAddress) { this.storAddress = storAddress; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public List<discounts> getDiscounts() { return discounts; }
    public void setDiscounts(List<discounts> discounts) { this.discounts = discounts; }
}