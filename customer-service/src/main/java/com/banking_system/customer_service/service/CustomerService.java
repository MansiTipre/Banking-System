package com.banking_system.customer_service.service;

import com.banking_system.common_model.dto.CustomerDto;
import com.banking_system.common_model.responce.ApiResponse;
import com.banking_system.customer_service.dto.requestDto.CreateCustomerRequest;
import com.banking_system.customer_service.dto.requestDto.LoginRequest;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    // ----------------- LOGIN -----------------
    CustomerDto login(LoginRequest request);

    // ----------------- CREATE CUSTOMER -----------------
    CustomerDto createCustomer(CreateCustomerRequest request);

    // ----------------- GET CUSTOMER BY ID -----------------
    CustomerDto getCustomer(UUID id);

    // ----------------- GET ALL CUSTOMERS -----------------
    List<CustomerDto> getAllCustomers();

    // ----------------- UPDATE CUSTOMER -----------------
    CustomerDto updateCustomer(UUID id, CreateCustomerRequest request);

    // ----------------- DELETE CUSTOMER -----------------
    boolean deleteCustomer(UUID id);

    boolean existsByUuid(UUID uuid);
}