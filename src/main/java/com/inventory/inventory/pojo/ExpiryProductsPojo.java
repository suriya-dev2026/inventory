package com.inventory.inventory.pojo;


import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ExpiryProductsPojo {

    private Integer id;

    private String productName;

    private Date expiryDate;

    private String expiryStatus;

    public ExpiryProductsPojo(Integer id,String productName,Date expiryDate,String expiryStatus){
        this.id = id;
        this.productName = productName;
        this.expiryDate = expiryDate;
        this.expiryStatus = expiryStatus;
    }

}
