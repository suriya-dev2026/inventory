package com.inventory.inventory.model.listeners;

import java.util.Date;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Supplier;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class SupplierListener {

    @PrePersist
    public void onCreate(Supplier supplier){
        supplier.setStatus(AppConstants.ACTIVE);
        supplier.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Supplier supplier){
        supplier.setUpdatedAt(new Date());
    }
}
