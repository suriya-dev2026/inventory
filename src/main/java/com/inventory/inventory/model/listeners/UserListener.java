package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.User;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class UserListener {
@PrePersist
    public void onCreate(User user){
        if(user.getStatus() ==null){
        user.setStatus(AppConstants.ACTIVE);
        }
        user.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(User user){
        user.setUpdatedAt(new Date());
    }
}
