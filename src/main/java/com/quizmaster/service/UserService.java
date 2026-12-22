package com.quizmaster.service;

import com.quizmaster.entity.User;
import com.quizmaster.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register New User
    public User registerUser(String fullName, String email, String password) {

        // Check Duplicate Email
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email address is already registered!");
        }

        // Encrypt Password
        String encryptedPassword = passwordEncoder.encode(password);

        // Create User Object
        User user = new User(
                fullName,
                email,
                encryptedPassword);

        // Save User in Database
        return userRepository.save(user);
    }

    // Find User By Email
    public User findByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElse(null);
    }
}