package com.banking_system.customer_service.dto.requestDto;

import lombok.Data;

@Data
public class CreateCustomerRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password; // input only
}
