package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.ProductPriceHistory;
import jakarta.persistence.PrePersist;
// import jakarta.persistence.PreUpdate;

public class ProductPriceHistoryListener {

    @PrePersist
    public void onCreate(ProductPriceHistory productPriceHistory){
        productPriceHistory.setStatus(AppConstants.ACTIVE);
        productPriceHistory.setCreatedAt(new Date());
    }

    // @PreUpdate
    // public Void update(ProductPriceHistory productPriceHistory){
    //     productPriceHistory.setUpdatedAt(new Date());
    // }
}
