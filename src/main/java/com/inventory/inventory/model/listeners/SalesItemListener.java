package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.SalesItem;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class SalesItemListener {

     @PrePersist
    public void onCreate(SalesItem salesItem){
        salesItem.setStatus(AppConstants.ACTIVE);
        salesItem.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(SalesItem salesItem){
        salesItem.setUpdatedAt(new Date());
    }
}
