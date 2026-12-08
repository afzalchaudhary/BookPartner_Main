package com.cg.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(name = "stores")
public class stores {

    @Id
    @Column(name = "stor_id", length = 4, nullable = false)
    private String stor_id;

    @Column(name = "stor_name", length = 40)
    private String stor_name;

    @Column(name = "stor_address", length = 40)
    private String stor_address;

    @Column(name = "city", length = 20)
    private String city;

    @Column(name = "state", length = 2)
    private String state;

    @Column(name = "zip", length = 5)
    private String zip;

    @OneToMany(mappedBy = "store")
    private List<discounts> discounts;

    public stores() {}

    public String getStor_id() { return stor_id; }
    public void setStor_id(String stor_id) { this.stor_id = stor_id; }

    public String getStor_name() { return stor_name; }
    public void setStor_name(String stor_name) { this.stor_name = stor_name; }

    public String getStor_address() { return stor_address; }
    public void setStor_address(String stor_address) { this.stor_address = stor_address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public List<discounts> getDiscounts() { return discounts; }
    public void setDiscounts(List<discounts> discounts) { this.discounts = discounts; }
}