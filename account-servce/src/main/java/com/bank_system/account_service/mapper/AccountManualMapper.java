package com.bank_system.account_service.mapper;

import com.bank_system.account_service.entity.Account;
import com.banking_system.common_model.dto.AccountDto;

import java.time.LocalDateTime;

public class AccountManualMapper {
    public static Account toEntity(AccountDto dto) {
        if (dto == null) return null;

        Account account = new Account();
        account.setId(dto.getId());
        account.setAccountNo(dto.getAccountNo());
        account.setCustomerId(dto.getCustomerId());
        account.setAccountType(dto.getAccountType());
        account.setBalance(dto.getBalance());
        account.setStatus(dto.getStatus());
        account.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDateTime.now());
        account.setUpdatedAt(dto.getUpdatedAt());
        return account;
    }

    // Convert Entity to DTO
    public static AccountDto toDto(Account entity) {
        if (entity == null) return null;

        AccountDto dto = new AccountDto();
        dto.setId(entity.getId());
        dto.setAccountNo(entity.getAccountNo());
        dto.setCustomerId(entity.getCustomerId());
        dto.setAccountType(entity.getAccountType());
        dto.setBalance(entity.getBalance());
        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
