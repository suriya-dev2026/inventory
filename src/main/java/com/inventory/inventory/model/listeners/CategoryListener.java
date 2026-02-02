package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.Category;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class CategoryListener {

    @PrePersist
    public void onCreate(Category category){
        category.setStatus(AppConstants.ACTIVE);
        category.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(Category category){
        category.setUpdatedAt(new Date());
    }
}
