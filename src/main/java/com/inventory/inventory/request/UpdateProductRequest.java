package com.inventory.inventory.request;

import java.time.LocalDate;
import com.inventory.inventory.validations.ValidCategoryId;
import com.inventory.inventory.validations.ValidSupplierId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UpdateProductRequest {

    private Integer id;

    @ValidCategoryId(message = "invalid category id and status is inactive")
    @NotNull(message = "category id is required")
    private Integer categoryId;

    @NotNull(message = "supplier id is required")
    @ValidSupplierId(message = "invalid supplier id and status is inactive")
    private Integer supplierId;

    @NotNull(message = "product name cannot be null")
    @NotBlank(message = "product name cannot be blank")
    @NotEmpty(message = "product name cannot be empty")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "product name must contain only letters")
    private String productName;

    @NotNull(message = "product price cannot be null")
    @Positive(message = "price must be greater than zero")
    private Double price;

    @NotNull(message = "re order level cannot be null")
    @Positive(message = "re order level must be greater than zero")
    private Integer reOrderLevel;

    @NotNull(message = "expiry date cannot be null")
    private LocalDate expiryDate;

}
