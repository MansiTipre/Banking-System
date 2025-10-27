package com.bank_system.account_service.service;

import com.banking_system.common_model.dto.AccountDto;

import java.util.*;


public interface AccountService {
    AccountDto createAccount(AccountDto dto);
    AccountDto getAccountById(Long id);
    List<AccountDto> getAccountsByCustomerId(UUID customerId);
    AccountDto updateAccount(Long id, AccountDto dto);
    void deleteAccount(Long id);
    boolean accountBelongsToCustomer(UUID accountId, UUID customerId);
}