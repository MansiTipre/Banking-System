package com.bank_system.transaction_serice.controller;

import com.bank_system.transaction_serice.service.TransactionService;
import com.bank_system.transaction_serice.service.TransactionServiceImpl;
import com.banking_system.common_model.dto.TransactionDto;
import com.banking_system.common_model.responce.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<TransactionDto>> createTransaction(@RequestBody TransactionDto dto) {
        TransactionDto created = service.createTransaction(dto);
        ApiResponse<TransactionDto> response = new ApiResponse<>("success", "Transaction created successfully", created);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/transactionId/{id}")
    public ResponseEntity<ApiResponse<TransactionDto>> getTransactionById(@PathVariable UUID id) {
        TransactionDto transaction = service.getTransactionById(id);
        ApiResponse<TransactionDto> response = new ApiResponse<>("success", "Transaction retrieved successfully", transaction);
        return ResponseEntity.ok(response);
    }

    // ✅ Get all Transactions for an Account
    @GetMapping("/account/{accountId}")
    public ResponseEntity<ApiResponse<List<TransactionDto>>> getTransactionsByAccountId(@PathVariable String accountId) {
        List<TransactionDto> transactions = service.getTransactionsByAccountId(accountId);
        ApiResponse<List<TransactionDto>> response = new ApiResponse<>("success", "Transactions by account retrieved successfully", transactions);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TransactionDto>>> getAllTransactions() {
        List<TransactionDto> transactions = service.getAllTransactions();
        ApiResponse<List<TransactionDto>> response = new ApiResponse<>("success", "All transactions retrieved successfully", transactions);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}/account/{accountId}/accountNo/{accountNo}")
    public ResponseEntity<ApiResponse<List<TransactionDto>>> getTransactionsByCustomerAndAccount(
            @PathVariable UUID customerId,
            @PathVariable UUID accountId,
            @PathVariable String accountNo) {

        List<TransactionDto> transactions = service.getTransactionsByCustomerAndAccount(customerId, accountId, accountNo);
        ApiResponse<List<TransactionDto>> response = new ApiResponse<>("success", "Transactions by customer and account retrieved successfully", transactions);
        return ResponseEntity.ok(response);
    }
}