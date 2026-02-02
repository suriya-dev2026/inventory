package com.inventory.inventory.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderDateRangeRequest {

    @NotNull(message = "from date cannot be null")
    private LocalDate fromDate;

    @NotNull(message = "to date cannot be null")
    private LocalDate toDate;

}
