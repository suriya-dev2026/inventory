package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Order;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class OrderListener {
    
 @PrePersist
    public void onCreate(Order order){
        order.setStatus(AppConstants.ACTIVE);
        order.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Order order){
        order.setUpdatedAt(new Date());
    }

}
