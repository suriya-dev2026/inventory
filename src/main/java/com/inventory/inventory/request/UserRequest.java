package com.inventory.inventory.request;

import com.inventory.inventory.marker.PasswordCheck;
import com.inventory.inventory.marker.UserNameCheck;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRequest {

    private Integer id;

    @NotBlank(message = "user name cannot be blank",groups = UserNameCheck.class)
    @NotNull(message = "user name cannot be null")
    private String userName;

    @NotBlank(message = "password cannot be blank",groups = PasswordCheck.class)
    @NotNull(message = "password cannot be null")
    private String password;

}
