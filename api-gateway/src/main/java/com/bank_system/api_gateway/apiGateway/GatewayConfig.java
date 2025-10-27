package com.bank_system.api_gateway.apiGateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("customer_service_route", r -> r.path("/customers/**")
                        .uri("lb://CUSTOMER-SERVICE"))
                .route("account_service_route", r -> r.path("/accounts/**")
                        .uri("lb://ACCOUNT-SERVICE"))
                .route("transaction_service_route", r -> r.path("/transactions/**")
                        .uri("lb://TRANSACTION-SERVICE"))
                .build();
    }
}
