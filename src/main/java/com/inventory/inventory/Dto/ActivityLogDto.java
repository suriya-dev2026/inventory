package com.inventory.inventory.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ActivityLogDto {

    public ActivityLogDto() {
       
    }

    private Long id;

    private Integer userId;

    private String userName;

    private String entityName;

    private String userAction;

    private String existingValue;

    private String updatedValue;

}
