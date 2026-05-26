package com.wipro.DataTransferObj;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;

    private String password;
}