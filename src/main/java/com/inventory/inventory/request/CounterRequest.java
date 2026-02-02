package com.inventory.inventory.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CounterRequest {

    private Integer id;
    
    @NotBlank(message = "counter name cannot be blank")
    @NotNull(message = "counter name cannot be null")
    private String counterName;
}
