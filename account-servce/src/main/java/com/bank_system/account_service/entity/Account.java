package com.bank_system.account_service.entity;

import com.banking_system.common_model.enums.AccountStatus;
import com.banking_system.common_model.enums.AccountType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String accountNo;

    @Column(nullable = false)
    private UUID customerId;

    private AccountType accountType;

    private BigDecimal balance;

    private AccountStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


//    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
//    private List<AccountBeneficiary> beneficiaries = new ArrayList<>();


//    @OneToOne(cascade = CascadeType.ALL)
//    private AccountSettings settings;
}