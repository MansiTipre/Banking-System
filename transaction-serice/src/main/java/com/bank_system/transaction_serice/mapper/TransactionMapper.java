package com.bank_system.transaction_serice.mapper;

import com.bank_system.transaction_serice.entity.Transaction;
import com.banking_system.common_model.dto.TransactionDto;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    // Convert DTO → Entity
    public Transaction toEntity(TransactionDto dto) {
        if (dto == null) {
            return null;
        }

        Transaction entity = new Transaction();
        entity.setId(dto.getId());
        entity.setFromAccountNo(dto.getFromAccountNo());
        entity.setToAccountNo(dto.getToAccountNo());
        entity.setAmount(dto.getAmount());
        entity.setType(dto.getType());
        entity.setTimestamp(dto.getTimestamp());
        entity.setStatus(dto.getStatus());
        return entity;
    }

    // Convert Entity → DTO
    public TransactionDto toDto(Transaction entity) {
        if (entity == null) {
            return null;
        }

        TransactionDto dto = new TransactionDto();
        dto.setId(entity.getId());
        dto.setFromAccountNo(entity.getFromAccountNo());
        dto.setToAccountNo(entity.getToAccountNo());
        dto.setAmount(entity.getAmount());
        dto.setType(entity.getType());
        dto.setTimestamp(entity.getTimestamp());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}
