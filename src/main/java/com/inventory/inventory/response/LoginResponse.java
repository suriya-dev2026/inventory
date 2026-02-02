package com.inventory.inventory.response;

import java.util.HashMap;
import java.util.Map;
import lombok.Data;

@Data
public class LoginResponse {

    Map<String,String> headers = new HashMap<>();

    private String accessToken;
    
    private String refreshToken;

    private Object requestInfo;

    public LoginResponse(String status, String message, Integer statusCode) {
        super();

        this.headers.put("status", status);

        this.headers.put("message", message);

        this.headers.put("statusCode", statusCode.toString());
    }

}
