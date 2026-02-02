package com.inventory.inventory.request;

import java.time.LocalDate;

import com.inventory.inventory.validations.ValidOrderId;
import com.inventory.inventory.validations.ValidProductId;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderReceivedRequest {

    @ValidOrderId(message = "order id does not exists")
    @NotNull(message = "order id cannot be null")
    private Integer orderId;

    @NotNull(message = "product id cannot be null")
    @ValidProductId(message = "product id does not exists")
    private Integer productId;

    @NotNull(message = "ordered quantity cannot be null")
    @Positive(message = "ordered quantity must be greater than zero")
    private Integer orderedQuantity;

    @NotNull(message = "received quantity cannot be null")
    @Positive(message = "received quantity must be greater than zero")
    private Integer receivedQuantity;

    @NotNull(message = "price cannot be null")
    @Positive(message = "price must be greater than zero")
    private Double price;

    @NotNull(message = "expiry date cannot be null")
    private LocalDate expiryDate;
}
