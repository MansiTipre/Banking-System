package com.banking_system.customer_service.controller;

import com.banking_system.common_model.dto.CustomerDto;
import com.banking_system.common_model.responce.ApiResponse;
import com.banking_system.customer_service.dto.requestDto.CreateCustomerRequest;
import com.banking_system.customer_service.dto.requestDto.LoginRequest;
import com.banking_system.customer_service.service.CustomerServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerServiceImpl service;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<CustomerDto>> login(@RequestBody LoginRequest request) {
        try {
            CustomerDto dto = service.login(request);
            return ResponseEntity.ok(new ApiResponse<>("success", "Login successful", dto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>("error", e.getMessage(), null));
        }
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<CustomerDto>> createCustomer(@RequestBody CreateCustomerRequest request) {
        try {
            CustomerDto dto = service.createCustomer(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>("success", "Customer created successfully", dto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>("error", e.getMessage(), null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomer(@PathVariable UUID id) {
        CustomerDto dto = service.getCustomer(id);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("error", "Customer not found", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "Customer retrieved", dto));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerDto>>> getAllCustomers() {
        List<CustomerDto> list = service.getAllCustomers();
        return ResponseEntity.ok(new ApiResponse<>("success", "All customers retrieved", list));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> updateCustomer(@PathVariable UUID id,
                                                                   @RequestBody CreateCustomerRequest request) {
        CustomerDto dto = service.updateCustomer(id, request);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("error", "Customer not found", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "Customer updated successfully", dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCustomer(@PathVariable UUID id) {
        boolean deleted = service.deleteCustomer(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("error", "Customer not found", null));
        }
        return ResponseEntity.ok(new ApiResponse<>("success", "Customer deleted successfully", "Deleted"));
    }

    @GetMapping("/exists/{uuid}")
    public ResponseEntity<Boolean> existsByUuid(@PathVariable UUID uuid) {
        boolean exists = service.existsById(uuid);
        return ResponseEntity.ok(exists);
    }
}