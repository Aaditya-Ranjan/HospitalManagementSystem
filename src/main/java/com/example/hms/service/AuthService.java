package com.example.hms.service;

import com.example.hms.config.JwtService;
import com.example.hms.dto.AuthRequest;
import com.example.hms.dto.AuthResponse;
import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import com.example.hms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService - handles all authentication business logic
 *
 * registerUser() : validates email, encodes password, saves user, returns success message
 * loginUser()    : authenticates credentials, generates JWT token, returns token in response
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // ─── Register ────────────────────────────────────────────────────────────

    public AuthResponse registerUser(AuthRequest request) {

        // Check if email already registered
        if (userRepository.existsByEmail(request.getEmail())) {
            return AuthResponse.builder()
                    .message("Email already registered. Please use a different email.")
                    .build();
        }

        // Build User entity - encode password before saving
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))  // BCrypt encode
                .role(Role.ADMIN)
                .build();

        // Save user to database
        userRepository.save(user);

        return AuthResponse.builder()
                .message("User registered successfully")
                .email(user.getEmail())
                .build();
    }

    // ─── Login ───────────────────────────────────────────────────────────────

    public AuthResponse loginUser(AuthRequest request) {

        // Authenticate using Spring Security's AuthenticationManager
        // This internally calls UserDetailsService.loadUserByUsername()
        // and verifies the encoded password using BCryptPasswordEncoder
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // If authentication passes (no exception), load user and generate token
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate JWT token using JwtService
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(jwtToken)
                .message("Login successful")
                .email(user.getEmail())
                .build();
    }
}
