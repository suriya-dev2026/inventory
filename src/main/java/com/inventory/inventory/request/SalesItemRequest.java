package com.inventory.inventory.request;

import com.inventory.inventory.validations.ValidProductId;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class SalesItemRequest {

    private Integer id;

    // @NotNull(message = "sales id cannot be null")
    // private Integer salesId;

    @NotNull(message = "product id cannot be null")
    @ValidProductId(message = "product id does not exists")
    private Integer productId;

    @NotNull(message = "quantity cannot be null")
    @Positive(message = "quantity must be greater than zero")
    private Integer quantity;

    @NotNull(message = "price cannot be null")
    private Double price;

    private Double discount;

    // @NotNull(message = "total price cannot be null")
    // @Positive(message = "total price must be greater than zero")
    private Double totalPrice;

}
