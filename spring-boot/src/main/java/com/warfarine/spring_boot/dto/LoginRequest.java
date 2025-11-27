package com.warfarine.spring_boot.dto;

import lombok.Data;

@Data
public class LoginRequest {
    public String email;
    public String password;
}