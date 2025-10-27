package com.bank_system.account_service.controller;

import com.bank_system.account_service.service.AccountService;
import com.banking_system.common_model.dto.AccountDto;
import com.banking_system.common_model.responce.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {


    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<ApiResponse<AccountDto>> create(@RequestBody AccountDto dto) {
        AccountDto created = accountService.createAccount(dto);
        ApiResponse<AccountDto> response = new ApiResponse<>("success", "Account created successfully", created);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountDto>> getById(@PathVariable Long id) {
        AccountDto account = accountService.getAccountById(id);
        ApiResponse<AccountDto> response = new ApiResponse<>("success", "Account fetched successfully", account);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<AccountDto>>> getByCustomer(@PathVariable UUID customerId) {
        List<AccountDto> accounts = accountService.getAccountsByCustomerId(customerId);
        ApiResponse<List<AccountDto>> response = new ApiResponse<>("success", "Accounts fetched successfully", accounts);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AccountDto>> update(@PathVariable Long id, @RequestBody AccountDto dto) {
        AccountDto updated = accountService.updateAccount(id, dto);
        ApiResponse<AccountDto> response = new ApiResponse<>("success", "Account updated successfully", updated);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        accountService.deleteAccount(id);
        ApiResponse<String> response = new ApiResponse<>("success", "Account deleted successfully", "Account deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{accountId}/customer/{customerId}")
    public ResponseEntity<Boolean> accountBelongsToCustomer(
            @PathVariable("accountId") UUID accountId,
            @PathVariable("customerId") UUID customerId) {

        boolean belongs = accountService.accountBelongsToCustomer(accountId, customerId);

        return ResponseEntity.ok(belongs);
    }

}
