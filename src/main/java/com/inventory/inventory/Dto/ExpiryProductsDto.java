package com.inventory.inventory.Dto;

import java.math.BigInteger;
import java.util.Date;

public interface ExpiryProductsDto {

    BigInteger id();

    String productName();

    Date expiryDate();

    String expiryStatus();
}
