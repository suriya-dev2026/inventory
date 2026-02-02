package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Product;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class ProductListener {

    @PrePersist
    public void onCreate(Product product){
        product.setStatus(AppConstants.ACTIVE);
        product.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Product product){
        product.setUpdatedAt(new Date());
    }
}
