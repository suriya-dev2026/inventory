package com.inventory.inventory.model.listeners;

import java.util.Date;

import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Stock;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class StockListener {

    @PrePersist
    public void onCreate(Stock stock){
        stock.setStatus(AppConstants.ACTIVE);
        stock.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Stock stock){
        stock.setUpdatedAt(new Date());
    }
}
