package com.bank_system.transaction_serice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "customer-service", url = "http://localhost:8081")
public interface CustomerClient {

    @GetMapping("/customers/exists/{uuid}")
    boolean existsByUuid(@PathVariable("uuid") UUID uuid);
}
