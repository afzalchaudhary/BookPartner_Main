package com.cg.projection;

import com.cg.entity.discounts;
import com.cg.entity.stores;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.rest.core.config.Projection;

import java.util.List;

@Projection(name = "storeDetails", types = stores.class)
public interface StoreProjection {

    @JsonProperty("stor_id")
    String getStorId();

    @JsonProperty("stor_name")
    String getStorName();

    @JsonProperty("stor_address")
    String getStorAddress();

    String getCity();
    String getState();
    String getZip();

    List<discounts> getDiscounts();
}