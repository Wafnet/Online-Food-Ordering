package com.online_food.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
