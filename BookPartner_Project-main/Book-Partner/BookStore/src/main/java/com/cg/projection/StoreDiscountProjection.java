package com.cg.projection;

import com.cg.entity.discounts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.core.config.Projection;
import java.math.BigDecimal;

@Projection(
        name = "storeDiscount",
        types = discounts.class
)
public interface StoreDiscountProjection {

    String getDiscounttype();

    Integer getLowqty();

    Integer getHighqty();

    BigDecimal getDiscount();

    @Value("#{target.store != null ? target.store.stor_id : null}")
    String getStor_id();

    @Value("#{target.store != null ? target.store.stor_name : 'All Stores (Global)'}")
    String getStor_name();

    @Value("#{target.store != null ? target.store.city : null}")
    String getCity();

    @Value("#{target.store != null ? target.store.state : null}")
    String getState();
}