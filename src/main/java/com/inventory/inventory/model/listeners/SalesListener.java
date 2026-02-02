package com.inventory.inventory.model.listeners;

import java.time.LocalDate;
import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Sales;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class SalesListener {

    @PrePersist
    public void onCreate(Sales sales){
        sales.setSalesDate(LocalDate.now());
        sales.setStatus(AppConstants.ACTIVE);
        sales.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Sales sales){
        sales.setUpdatedAt(new Date());
    }
}
