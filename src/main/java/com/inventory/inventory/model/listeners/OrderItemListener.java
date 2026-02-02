package com.inventory.inventory.model.listeners;

import java.util.Date;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.OrderItem;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class OrderItemListener {

    @PrePersist
    public void onCreate(OrderItem orderItem){
        orderItem.setStatus(AppConstants.ACTIVE);
        orderItem.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(OrderItem orderItem){
        orderItem.setUpdatedAt(new Date());
    }
}
