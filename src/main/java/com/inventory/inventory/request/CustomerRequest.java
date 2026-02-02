package com.inventory.inventory.request;

import com.inventory.inventory.validations.ValidContactNumber;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerRequest {
    
    private Integer id;

    @NotBlank(message = "customer name cannot be blank")
    @NotNull(message = "customer name cannot be null")
    private String customerName;

    @NotBlank(message = "customer contact number cannot be blank")
    @NotNull(message = "customer contact number cannot be null")
    @ValidContactNumber(message = "contact number starts with 6,7,8,9 and must be 10 digits")
    private String contactNumber;

    @NotBlank(message = "customer address cannot be blank")
    @NotNull(message = "customer address cannot be null")
    private String address;

}
