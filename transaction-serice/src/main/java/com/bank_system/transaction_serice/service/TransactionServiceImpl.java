package com.bank_system.transaction_serice.service;

import com.bank_system.transaction_serice.client.AccountServiceClient;
import com.bank_system.transaction_serice.client.CustomerClient;
import com.bank_system.transaction_serice.entity.Transaction;
import com.bank_system.transaction_serice.mapper.TransactionMapper;
import com.bank_system.transaction_serice.repository.TransactionRepository;
import com.banking_system.common_model.dto.TransactionDto;
import com.banking_system.common_model.enums.TransactionStatus;
import com.banking_system.common_model.responce.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;


@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository repository;

    @Autowired
    private CustomerClient customerClient;

    @Autowired
    private AccountServiceClient accountClient;

    @Autowired
    private TransactionMapper mapper;

    @Override
    @CacheEvict (value = {"transactions", "transactionsByAccount", "transactionsByCustomerAccount"}, allEntries = true)
    public TransactionDto createTransaction(TransactionDto dto) {
        Transaction transaction = mapper.toEntity(dto);
        transaction.setTimestamp(Instant.now());
        transaction.setStatus(TransactionStatus.PENDING);

        Transaction saved = repository.save(transaction);
        return mapper.toDto(saved);
    }

    @Override
    @Cacheable(value = "transactions", key = "#id")
    public TransactionDto getTransactionById(UUID id) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        return mapper.toDto(transaction);
    }

    @Override
    @Cacheable(value = "transactionsByAccount", key = "#accountNo")
    public List<TransactionDto> getTransactionsByAccountId(String accountNo) {
        return repository.findByFromAccountNoOrToAccountNo(accountNo, accountNo)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "allTransactions")
    public List<TransactionDto> getAllTransactions() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "transactionsByCustomerAccount", key = "#customerId.toString() + '_' + #accountId.toString()")
    public List<TransactionDto> getTransactionsByCustomerAndAccount(UUID customerId, UUID accountId, String accountNo) {
        boolean customerExists = customerClient.existsByUuid(customerId);
        if (!customerExists) {
            throw new RuntimeException("Customer not found");
        }

        boolean validAccount = accountClient.accountBelongsToCustomer(accountId, customerId);
        if (!validAccount) {
            throw new RuntimeException("Account does not belong to customer");
        }

        return repository.findByFromAccountNoOrToAccountNo(accountNo, accountNo)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}