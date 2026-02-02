package com.inventory.inventory.model.listeners;

import java.util.Date;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.OrderItemReceived;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class OrderItemReceivedListener {

    @PrePersist
    public void onCreateOrderItemReceived(OrderItemReceived orderItemReceived){
        orderItemReceived.setStatus(AppConstants.ACTIVE);
        orderItemReceived.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdateOrderItemReceived(OrderItemReceived orderItemReceived){
        orderItemReceived.setUpdatedAt(new Date());
    }
}
