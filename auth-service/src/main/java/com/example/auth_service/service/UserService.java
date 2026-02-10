package com.example.auth_service.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.auth_service.exception.EmailAlreadyExistsException;
import com.example.auth_service.model.User;
import com.example.auth_service.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Register a new user with email and password.
     * @param email User email
     * @param password Plain text password
     * @param role User role (default: USER)
     * @return Saved user
     * @throws EmailAlreadyExistsException if email already exists
     */
    public User registerUser(String email, String password, String role) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException("Email '" + email + "' is already registered.");
        }

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole(role != null ? role : "USER");

        return userRepository.save(newUser);
    }

    /**
     * Register a new user with default USER role.
     * @param email User email
     * @param password Plain text password
     * @return Saved user
     * @throws EmailAlreadyExistsException if email already exists
     */
    public User registerUser(String email, String password) {
        return registerUser(email, password, "USER");
    }
}
