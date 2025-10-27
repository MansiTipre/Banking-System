package com.bank_system.account_service.service;

import com.bank_system.account_service.client.CustomerClient;
import com.bank_system.account_service.entity.Account;
import com.bank_system.account_service.mapper.AccountManualMapper;
//import com.bank_system.account_servce.mapper.AccountMapper;
import com.bank_system.account_service.repository.AccountRepository;
import com.banking_system.common_model.dto.AccountDto;
import com.banking_system.common_model.enums.AccountStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {


    private final AccountRepository accountRepository;
//    private final AccountMapper accountMapper;
    private final CustomerClient customerClient;
//    private final AccountManualMapper accountManualMapper;


    @Override
    @CachePut(value = "accounts", key = "#result.id") // cache after creating
    public AccountDto createAccount(AccountDto dto) {
        // Check if customer exists using CustomerService
        boolean customerExists = customerClient.existsByUuid(dto.getCustomerId());
        if (!customerExists) {
            throw new RuntimeException("Customer with UUID " + dto.getCustomerId() + " does not exist");
        }

//        Account account = accountMapper.toEntity(dto);

        Account account = new Account();
        account.setCustomerId(dto.getCustomerId());
        account.setBalance(dto.getBalance());
        account.setAccountType(dto.getAccountType());


        String accountNumber = generateRandomAccountNumber();
        account.setAccountNo(accountNumber);
        account.setStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(java.time.LocalDateTime.now());
        account.setUpdatedAt(java.time.LocalDateTime.now());

        Account createdAccount=accountRepository.save(account);
//        return accountMapper.toDto(createdAccount);
        AccountDto saved = new AccountDto();
        saved.setId(createdAccount.getId());
        saved.setAccountNo(createdAccount.getAccountNo());
        saved.setAccountType(createdAccount.getAccountType());
        saved.setCustomerId(createdAccount.getCustomerId());
        saved.setBalance(createdAccount.getBalance());
        saved.setStatus(createdAccount.getStatus());
        saved.setCreatedAt(createdAccount.getCreatedAt());
        saved.setUpdatedAt(createdAccount.getUpdatedAt());

        return saved;
    }

    // Helper method to generate 12-digit random number
    private String generateRandomAccountNumber() {
        long min = 100000000000L; // smallest 12-digit number
        long max = 999999999999L; // largest 12-digit number
        long number = (long) (Math.random() * (max - min + 1) + min);
        return String.valueOf(number);
    }

    @Override
    @Cacheable(value = "accounts", key = "#id")
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return AccountManualMapper.toDto(account);
    }


    @Override
    @Cacheable(value = "accountsByCustomer", key = "#customerId")
    public List<AccountDto> getAccountsByCustomerId(UUID customerId) {
      return accountRepository.findByCustomerId(customerId)
                .stream().map(AccountManualMapper::toDto).toList();
    }


    @Override
    @CachePut(value = "accounts", key = "#id")
    public AccountDto updateAccount(Long id, AccountDto dto) {
        Account existing = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        existing.setAccountType(dto.getAccountType());
        existing.setBalance(dto.getBalance());
        existing.setStatus(dto.getStatus());
        existing.setUpdatedAt(java.time.LocalDateTime.now());
        return AccountManualMapper.toDto(accountRepository.save(existing));
    }


    @Override
    @CacheEvict(value = "accounts", key = "#id")
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    @Override
    public boolean accountBelongsToCustomer(UUID accountId, UUID customerId) {
        return accountRepository.findById(accountId)
                .map(account -> account.getCustomerId().equals(customerId))
                .orElse(false);
    }
}
