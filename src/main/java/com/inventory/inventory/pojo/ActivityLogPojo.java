package com.inventory.inventory.pojo;

import lombok.Data;

@Data
public class ActivityLogPojo {

    private Long id;

    private Integer userId;

    private String userName;

    private String entityName;

    private String userAction;

    private Object existingValue;

    private Object updatedValue;
    
}
