package com.inventory.inventory.Dto;

import java.math.BigInteger;

public interface PendingItemsDto {

    BigInteger getOrderId();

    BigInteger getProductId();

    String getProductName();

    BigInteger getOrderedQuantity();

    BigInteger getReceivedQuantity();

    BigInteger getPendingQuantity();
    
}
