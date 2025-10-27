package com.banking_system.customer_service.config;

import com.banking_system.customer_service.encryption.AesGcmCryptoService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Base64;


@Component
public class CryptoConfig {

    @Value("${app.crypto.aes-key}")
    private String aesKey; // Base64 or hex

    @Bean
    public AesGcmCryptoService cryptoService() throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(aesKey);
        return new AesGcmCryptoService(keyBytes);
    }

    @PostConstruct
    public void init() {
        try {
            byte[] key = Base64.getDecoder().decode(aesKey);
            AesGcmCryptoService.setCryptoService(new AesGcmCryptoService(key));
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize crypto service", e);
        }
    }
}
