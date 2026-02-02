package com.inventory.inventory.request;

import java.time.LocalDate;
import java.util.List;
import com.inventory.inventory.validations.ValidCounterId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SalesRequest {

    private Integer id;

    private String billNo;

    @NotNull(message = "counter id cannot be null")
    @ValidCounterId(message ="counter id does not exist and status is inactive")
    private Integer counterId;

    // @NotNull(message = "customer id cannot be null")
    private Integer customerId;

    private String salesType;

    private LocalDate salesDate;

    //@NotNull(message = "net amount cannot be null")
    private Double netAmount;

    @Valid
    @NotNull(message = "sales items cannot be null")
    @Size(min = 1 ,message = "sales items cannot be zero")
    private List<SalesItemRequest> salesItems;

}
