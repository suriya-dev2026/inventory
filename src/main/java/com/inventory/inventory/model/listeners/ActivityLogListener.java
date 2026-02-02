package com.inventory.inventory.model.listeners;

import java.util.Date;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.model.ActivityLog;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class ActivityLogListener {

    @PrePersist
    public void onCreate(ActivityLog activityLog){
        activityLog.setStatus(AppConstants.ACTIVE);
        activityLog.setCreatedAt(new Date());
    }

    @PreUpdate
    public void onUpdate(ActivityLog activityLog){
        activityLog.setUpdatedAt(new Date());
    }
}
