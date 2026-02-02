package com.inventory.inventory.request;

import com.inventory.inventory.validations.ValidOrderId;
import com.inventory.inventory.validations.ValidProductId;
import com.inventory.inventory.validations.ValidUserId;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductPriceHistoryRequest {

    private Integer id;

    @ValidProductId(message = "product id does not exists")
    @NotNull(message = "product id cannot be null")
    private Integer productId;

    @ValidOrderId(message = "order id does not exists")
    @NotNull(message = "order id cannot be null")
    private Integer orderId;

    @ValidUserId(message = "user id does not exists")
    @NotNull(message = "user id cannot be null")
    private Integer userId;

    @NotNull(message = "current price cannot be null")
    @Positive(message = "current price must be greater than zero")
    private Double currentPrice;

    @NotNull(message = "revised price cannot be null")
    @Positive(message = "revised price must be greater than zero")
    private Double revisedPrice;
    
}
