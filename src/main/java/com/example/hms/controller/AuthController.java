package com.example.hms.controller;

import com.example.hms.dto.AuthRequest;
import com.example.hms.dto.AuthResponse;
import com.example.hms.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AuthController - handles authentication APIs
 *
 * POST /api/auth/register  → register new user (open - no token needed)
 * POST /api/auth/login     → login and get JWT token (open - no token needed)
 *
 * These endpoints are configured as public in SecurityConfig
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Register a new user
     * POST /api/auth/register
     *
     * Request body:
     * {
     *   "name": "Admin User",
     *   "email": "admin@gmail.com",
     *   "password": "Admin@123"
     * }
     *
     * Response:
     * {
     *   "message": "User registered successfully",
     *   "email": "admin@gmail.com"
     * }
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody AuthRequest request) {
        AuthResponse response = authService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Login user and get JWT token
     * POST /api/auth/login
     *
     * Request body:
     * {
     *   "email": "admin@gmail.com",
     *   "password": "Admin@123"
     * }
     *
     * Response:
     * {
     *   "token": "eyJhbGciOiJIUzI1NiJ9...",
     *   "message": "Login successful",
     *   "email": "admin@gmail.com"
     * }
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody AuthRequest request) {
        AuthResponse response = authService.loginUser(request);
        return ResponseEntity.ok(response);
    }
}
