package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Counter;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class CounterListener {

    @PrePersist
    public void onCreate(Counter counter){
        counter.setStatus(AppConstants.ACTIVE);
        counter.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Counter counter){
        counter.setUpdatedAt(new Date());
    }
}
