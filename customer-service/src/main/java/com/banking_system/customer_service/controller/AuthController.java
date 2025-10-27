package com.banking_system.customer_service.controller;

import com.banking_system.customer_service.config.JwtUtil;
import com.banking_system.customer_service.dto.requestDto.LoginRequest;
import com.banking_system.customer_service.entity.Customer;
import com.banking_system.customer_service.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;
    private final CustomerRepository userService; // implement to load/validate users
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Customer user = userService.findByEmail(req.getEmail()).get();
        if (user == null || !passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }

//        String token = jwtUtil.generateToken(user.getEmail(), List.of(user.getRole()), Map.of("userId", user.getId().toString()));

        String token = jwtUtil.generateToken(user.getEmail(), Map.of("userId", user.getId().toString()));
        return ResponseEntity.ok(Map.of("token", token));
    }
}

//class AuthRequest {
//    private String email;
//    private String password;
//    // getters/setters
//}
