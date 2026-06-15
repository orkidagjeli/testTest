package com.facilization.conference_demo.services;

import com.facilization.conference_demo.model.Users;
import com.facilization.conference_demo.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE
    public Users createUser(Users user) {
        return userRepository.save(user);
    }

    // GET by ID
    public Users getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    // GET all
    public Page<Users> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }
    // DELETE
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}