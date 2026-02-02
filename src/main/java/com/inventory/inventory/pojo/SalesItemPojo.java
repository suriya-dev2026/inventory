package com.inventory.inventory.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SalesItemPojo {

    private Integer id;

    private String productName;

    private Integer quantity;

}
