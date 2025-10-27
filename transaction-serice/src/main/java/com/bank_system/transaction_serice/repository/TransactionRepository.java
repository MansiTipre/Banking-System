package com.bank_system.transaction_serice.repository;

import com.bank_system.transaction_serice.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    List<Transaction> findByFromAccountNoOrToAccountNo(String fromAccountNo, String toAccountNo);

//    Transaction findAllByAccountNo(String accountNo);

//    List<Transaction> findByFromAccountIdOrToAccountId(UUID accountId, UUID accountId1);
}
