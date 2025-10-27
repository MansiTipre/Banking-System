package com.bank_system.account_service.repository;

import com.bank_system.account_service.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;


public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNo(String accountNumber);
    List<Account> findByCustomerId(UUID customerId);

    Optional<Account> findById(UUID accountId);
}
