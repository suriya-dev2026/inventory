package com.inventory.inventory.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LowStockDto {

    private Integer productId;

    private String productName;

    private Integer availableQuantity;

    private Integer reOrderLevel;

}
