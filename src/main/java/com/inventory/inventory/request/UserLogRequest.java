package com.inventory.inventory.request;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UserLogRequest {

    private Integer id;

    private LocalDateTime loggedInTime;

    private LocalDateTime loggedOutTime;

    private String action;

    private String attemptedUserName;

    private String attemptedPassword;

    private String returnResult;

    private String status;
    
}
