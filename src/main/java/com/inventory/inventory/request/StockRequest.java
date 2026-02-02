package com.inventory.inventory.request;

import com.inventory.inventory.validations.ValidProductId;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StockRequest {

    private Integer id;

    @ValidProductId(message = "product id does not exists")
    @NotNull(message = "product id cannot be null")
    private Integer productId;

    @NotNull(message = "available quantity cannot be null")
    @Min(value = 0,message = "available quantity cannot be negative")
    private Integer availableQuantity;

}
