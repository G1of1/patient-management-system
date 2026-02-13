package com.example.auth_service.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_service.dto.LoginRequestDTO;
import com.example.auth_service.dto.RegisterRequestDTO;
import com.example.auth_service.exception.PasswordMismatchException;
import com.example.auth_service.model.User;
import com.example.auth_service.util.JWTUtil;

import io.jsonwebtoken.JwtException;

@Service
public class AuthService {
    public final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtil jwtUtil;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder, JWTUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    
    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO) {
        Optional<String> token = userService.findByEmail(loginRequestDTO.getEmail())
            .filter(user -> passwordEncoder.matches(loginRequestDTO.getPassword(),
                user.getPassword()))
            .map(user -> jwtUtil.generateToken(user.getEmail(), user.getId(), user.getRole(), user.getDepartment()));
        return token;
    }

    /**
     * Register a new user.
     * @param registerRequestDTO Registration request containing email and password
     * @return Registered user
     * @throws PasswordMismatchException if password and confirm password don't match
     */
    public User register(RegisterRequestDTO registerRequestDTO) {
        // Validate passwords match
        if (!registerRequestDTO.getPassword().equals(registerRequestDTO.getConfirmPassword())) {
            throw new PasswordMismatchException("Passwords do not match.");
        }

        // Register user with USER role by default
        return userService.registerUser(registerRequestDTO.getEmail(), registerRequestDTO.getPassword(), "USER");
    }
  
    public boolean validateToken(String token) {
        try {
            jwtUtil.validateToken(token);
            return true;
        } catch (JwtException e){
            return false;
        }
    }

}
