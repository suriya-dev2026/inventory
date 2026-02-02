package com.inventory.inventory.request;

import java.util.List;
//import com.inventory.inventory.validations.ValidOrderId;
//import com.inventory.inventory.validations.ValidProductId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemReceivedRequest {

    private Integer id;

    // @ValidOrderId(message = "order id does not exists")
    // @NotNull(message = "order id cannot be null")
    // private Integer orderId;

    // @ValidProductId(message = "product id does not exists")
    // @NotNull(message = "product id cannot be null")
    // private Integer productId;

    // @NotNull(message = "order quantity cannot be null")
    // private Integer orderedQuantity;

    // @NotNull(message = "received quantity cannot be null")
    // private Integer receivedQuantity;

    // @NotNull(message = "price cannot be null")
    // private Double price;

    @Valid
    @NotNull(message = "received items cannot be null")
    private List<OrderReceivedRequest> receivedItems;
    
}
