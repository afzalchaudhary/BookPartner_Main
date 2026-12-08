package com.cg.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "discounts")
public class discounts {

    @Id
    @Column(name = "discounttype", length = 40, nullable = false)
    private String discounttype;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stor_id", referencedColumnName = "stor_id")
    private stores store;

    @Column(name = "lowqty")
    private Integer lowqty;

    @Column(name = "highqty")
    private Integer highqty;

    @Column(name = "discount", precision = 4, scale = 2, nullable = false)
    private BigDecimal discount;

    public discounts() {}

    public String getDiscounttype() { return discounttype; }
    public void setDiscounttype(String discounttype) { this.discounttype = discounttype; }

    public stores getStore() { return store; }
    public void setStore(stores store) { this.store = store; }

    public Integer getLowqty() { return lowqty; }
    public void setLowqty(Integer lowqty) { this.lowqty = lowqty; }

    public Integer getHighqty() { return highqty; }
    public void setHighqty(Integer highqty) { this.highqty = highqty; }

    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }
}