package com.inventory.inventory.request;

import java.time.LocalDate;
import java.util.List;

import com.inventory.inventory.validations.ValidSupplierId;
import com.inventory.inventory.validations.ValidUserId;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OrderRequest {

    private Integer id;

    @NotNull(message = "user id cannot be null")
    @ValidUserId(message ="invalid user id and status is inactive")
    private Integer userId;

    @NotNull(message = "supplier id cannot be null")
    @ValidSupplierId(message = "invalid supplier id and status is inactive")
    private Integer supplierId;

    @NotNull(message = "order date cannot be null")
    @PastOrPresent(message = "order date cannot be in the future")
    private LocalDate orderDate;

    @Valid
    @NotNull(message = "order items cannot be null")
    @Size(min =1 , message = "order items cannot be zero")
    private List<OrderItemRequest> orderItems;
    
}
