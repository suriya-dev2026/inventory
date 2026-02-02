package com.inventory.inventory.response;

import java.util.HashMap;
import java.util.Map;

import lombok.Data;

@Data
public class ErrorResponse {

    Map<String, Object> headers = new HashMap<>();

    Map<String, String> errorList = new HashMap<>();

    public ErrorResponse(String status, Object code){

        this.headers.put("status",status);
        this.headers.put("statusCode", code);
    }
}
