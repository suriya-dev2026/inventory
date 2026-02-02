package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Customer;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class CustomerListener {

    @PrePersist
    public void onCreate(Customer customer){
        customer.setStatus(AppConstants.ACTIVE);
        customer.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Customer customer){
        customer.setUpdatedAt(new Date());
    }
}
