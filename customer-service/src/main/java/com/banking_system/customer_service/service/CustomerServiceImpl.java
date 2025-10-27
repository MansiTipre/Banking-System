package com.banking_system.customer_service.service;

//import com.banking_system.common_model.dto.CustomerDto;
//import com.banking_system.common_model.responce.ApiResponse;
//import com.banking_system.customer_service.config.JwtUtil;
import com.banking_system.common_model.dto.CustomerDto;
import com.banking_system.common_model.responce.ApiResponse;
import com.banking_system.customer_service.config.JwtUtil;
import com.banking_system.customer_service.dto.requestDto.CreateCustomerRequest;
import com.banking_system.customer_service.dto.requestDto.LoginRequest;
import com.banking_system.customer_service.encryption.AesGcmCryptoService;
import com.banking_system.customer_service.entity.Customer;
import com.banking_system.customer_service.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class CustomerServiceImpl {

    private final CustomerRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AesGcmCryptoService cryptoService;

    @CachePut(value = "customers", key = "#result.id")
    @CacheEvict(value = "customersAll", allEntries = true)
    public CustomerDto createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());

        // Encrypt phone (optional)
        try {
            customer.setPhone(cryptoService.encrypt(request.getPhone()));
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt phone");
        }

        // Hash password before saving
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        customer.setPassword(hashedPassword);

        // Save customer
        customer = repository.save(customer);

        return mapToDto(customer);
    }

    public CustomerDto login(LoginRequest request) {
        // Step 1: Find user by email
        Customer customer = repository.findByEmail(request.getEmail()).orElse(null);

        if (customer == null) {
            throw new RuntimeException("User not found");
        }

        // Step 2: Validate password using BCrypt
        if (!passwordEncoder.matches(request.getPassword(), customer.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("firstName", customer.getFirstName());
        extraClaims.put("lastName", customer.getLastName());

        String token = jwtUtil.generateToken(customer.getEmail(), extraClaims);

        CustomerDto dto = mapToDto(customer);
        dto.setToken(token);

        try {
            dto.setPhone(cryptoService.decrypt(customer.getPhone()));
        } catch (Exception e) {
            dto.setPhone("****");
        }

        return dto;
    }

    @Cacheable(value = "customers", key = "#id")
    public CustomerDto getCustomer(UUID id) {
        return repository.findById(id)
                .map(this::mapToDto)
                .orElse(null);
    }

    @Cacheable(value = "customersAll")
    public List<CustomerDto> getAllCustomers() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @CachePut(value = "customers", key = "#id")
    @CacheEvict(value = "customersAll", allEntries = true)
    public CustomerDto updateCustomer(UUID id, CreateCustomerRequest request) {
        return repository.findById(id).map(customer -> {
            customer.setFirstName(request.getFirstName());
            customer.setLastName(request.getLastName());
            customer.setEmail(request.getEmail());
            customer.setPhone(request.getPhone());
            if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                customer.setPassword(passwordEncoder.encode(request.getPassword()));
            }
            repository.save(customer);
            return mapToDto(customer);
        }).orElse(null);
    }

    @Caching(evict = {
            @CacheEvict(value = "customers", key = "#id"),
            @CacheEvict(value = "customersAll", allEntries = true)
    })
    public boolean deleteCustomer(UUID id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // ----------------- MAPPER -----------------
    private CustomerDto mapToDto(Customer customer) {
        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        return dto;
    }

    public boolean existsById(UUID id) {
        return repository.existsById(id);
    }
}