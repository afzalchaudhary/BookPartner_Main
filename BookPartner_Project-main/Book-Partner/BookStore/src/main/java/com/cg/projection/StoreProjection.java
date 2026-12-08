package com.cg.projection;

import com.cg.entity.discounts;
import com.cg.entity.stores;
import org.springframework.data.rest.core.config.Projection;
import java.util.List;

@Projection(
        name = "storeDetails",
        types = stores.class
)
public interface StoreProjection {

    String getStor_id();

    String getStor_name();

    String getStor_address();

    String getCity();

    String getState();

    String getZip();

    List<discounts> getDiscounts();
}