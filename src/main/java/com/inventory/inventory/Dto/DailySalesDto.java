package com.inventory.inventory.Dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;

public interface DailySalesDto {

    LocalDate salesDate();

    BigInteger totalBills();

    BigDecimal totalSales();

}
