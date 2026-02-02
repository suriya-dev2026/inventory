package com.inventory.inventory.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryRequest {

    private Integer id;
    
    @NotBlank(message = "category name cannot be blank")
    @NotNull(message = "category name cannot be null")
    private String categoryName;

}
