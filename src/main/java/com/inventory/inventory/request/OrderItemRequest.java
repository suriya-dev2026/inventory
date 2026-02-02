package com.inventory.inventory.request;

//import com.inventory.inventory.validations.ValidOrderId;
// import com.inventory.inventory.validations.ValidOrderId;
import com.inventory.inventory.validations.ValidProductId;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {

    private Integer id;

    // @ValidOrderId(message = "order id does not exists")
    // @NotNull(message ="order id cannot be null")
    // private Integer orderId;

    @NotNull(message = "product id cannot be null")
    @ValidProductId(message = "product id does not exists")
    private Integer productId;

    @NotNull(message = "quantity cannot be null")
    @Min(value = 1, message = "quantity must be at least 1")
    private Integer quantity;

}
