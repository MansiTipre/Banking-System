package com.banking_system.customer_service.dto.requestDto;
import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
