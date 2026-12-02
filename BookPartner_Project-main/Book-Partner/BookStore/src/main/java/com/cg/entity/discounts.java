package com.cg.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class discounts {
    @Id
    private int stor_id;
    private String discounttype;
    private int lowqty;
    private int highqty;

    public int getStor_id() {
        return stor_id;
    }

    public void setStor_id(int stor_id) {
        this.stor_id = stor_id;
    }

    public String getDiscounttype() {
        return discounttype;
    }

    public void setDiscounttype(String discounttype) {
        this.discounttype = discounttype;
    }

    public int getLowqty() {
        return lowqty;
    }

    public void setLowqty(int lowqty) {
        this.lowqty = lowqty;
    }

    public int getHighqty() {
        return highqty;
    }

    public void setHighqty(int highqty) {
        this.highqty = highqty;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    private float discount;
}

