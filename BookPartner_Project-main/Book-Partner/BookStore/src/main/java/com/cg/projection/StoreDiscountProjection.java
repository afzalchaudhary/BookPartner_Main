package com.cg.projection;

import com.cg.entity.discounts;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.core.config.Projection;

import java.math.BigDecimal;

@Projection(name = "storeDiscount", types = discounts.class)
public interface StoreDiscountProjection {

    String getDiscounttype();
    Integer getLowqty();
    Integer getHighqty();
    BigDecimal getDiscount();

    @JsonProperty("stor_id")
    @Value("#{target.store != null ? target.store.storId : null}")
    String getStorId();

    @JsonProperty("stor_name")
    @Value("#{target.store != null ? target.store.storName : 'All Stores (Global)'}")
    String getStorName();

    @Value("#{target.store != null ? target.store.city : null}")
    String getCity();

    @Value("#{target.store != null ? target.store.state : null}")
    String getState();
}