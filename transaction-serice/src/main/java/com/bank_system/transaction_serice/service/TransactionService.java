package com.bank_system.transaction_serice.service;

import com.banking_system.common_model.dto.TransactionDto;
import com.banking_system.common_model.responce.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface TransactionService {

    TransactionDto createTransaction(TransactionDto dto);

    TransactionDto getTransactionById(UUID id);

    List<TransactionDto> getTransactionsByAccountId(String accountId);

    List<TransactionDto> getAllTransactions();

    List<TransactionDto> getTransactionsByCustomerAndAccount(UUID customerId,UUID accountId, String accountNo);
}