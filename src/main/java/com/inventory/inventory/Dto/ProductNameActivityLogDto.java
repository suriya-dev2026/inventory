package com.inventory.inventory.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductNameActivityLogDto {

    private Long id;

    private Integer userId;

    private String userName;

    private String entityName;

    private String productName;

    private String userAction;

    private String existingValue;

    private String updatedValue;

}
