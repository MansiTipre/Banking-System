package com.bank_system.transaction_serice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "account-service",url = "http://localhost:8082")
public interface AccountServiceClient {

    @GetMapping("/accounts/{accountId}/customer/{customerId}")
    boolean accountBelongsToCustomer(
            @PathVariable("accountId") UUID accountId,
            @PathVariable("customerId") UUID customerId);
}