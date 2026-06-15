package com.facilization.conference_demo.services;

import com.facilization.conference_demo.dto.RegisterRequest;
import com.facilization.conference_demo.model.Users;
import com.facilization.conference_demo.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest request) {

        // check if user exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // create user
        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // encrypt password (IMPORTANT for Basic Auth compatibility)
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return "User registered successfully";
    }
}