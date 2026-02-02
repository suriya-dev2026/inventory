package com.inventory.inventory.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SupplierRequest {

    private Integer id;

    @NotBlank(message = "supplier name cannot be blank")
    @NotNull(message = "supplier name cannot be null")
    private String supplierName;

    @NotBlank(message = "supplier contact number cannot be blank")
    @NotNull(message = "supplier contact number cannot be null")
    @Pattern(regexp = "^\\d{10}$", message = "contact number must be 10 digits")
    private String contactNumber;
}
