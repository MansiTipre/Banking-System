package com.bank_system.transaction_serice.entity;

import com.banking_system.common_model.enums.TransactionStatus;
import com.banking_system.common_model.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue
    private UUID id;

    private String fromAccountNo;
    private String toAccountNo;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private Instant timestamp;
    private TransactionStatus status;
}
