package com.fabian.auth_test.controller;

import com.fabian.auth_test.dto.LoginRequestDto;
import com.fabian.auth_test.dto.UserDto;
import com.fabian.auth_test.security.JwtUtil;
import com.fabian.auth_test.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;
    private static final Logger auditLogger = LoggerFactory.getLogger("AUDIT");

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Validated @RequestBody UserDto userDto) {
        authService.registerUser(userDto);
        auditLogger.info("User registered successfully: {}", userDto.getUsername());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Validated @RequestBody LoginRequestDto loginRequest) {
        authService.loginUser(loginRequest);
        final String jwt = jwtUtil.generateToken(loginRequest.getUsername());
        auditLogger.info("User logged in successfully: {}", loginRequest.getUsername());
        return ResponseEntity.ok(Collections.singletonMap("jwt", jwt));
    }
}