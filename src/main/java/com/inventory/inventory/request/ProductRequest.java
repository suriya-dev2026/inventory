package com.inventory.inventory.request;

import com.inventory.inventory.validations.ValidProductId;
import com.inventory.inventory.validations.ValidStatus;
import lombok.Data;

@Data
public class ProductRequest {

  @ValidProductId(message = "product id does not exists")
  private Integer id;

  @ValidStatus(message = "status only active or inactive")
  private String status;

  }
