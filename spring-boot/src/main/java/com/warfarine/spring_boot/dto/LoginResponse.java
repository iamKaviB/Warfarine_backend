package com.warfarine.spring_boot.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private Long userId;
    private String msg;
    private String username;
    private String role;
}
