package com.facilization.conference_demo.controllers;

import com.facilization.conference_demo.model.Users;
import com.facilization.conference_demo.services.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // POST /api/users
    @PostMapping
    public Users createUser(@Valid @RequestBody Users user) {
        return userService.createUser(user);
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public Users getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // GET /api/users?page=0&size=10
    @GetMapping
    public Page<Users> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return (Page<Users>) userService.getAllUsers(PageRequest.of(page, size));
    }
}
