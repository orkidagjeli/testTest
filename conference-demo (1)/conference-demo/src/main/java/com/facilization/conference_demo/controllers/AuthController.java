package com.facilization.conference_demo.controllers;

import com.facilization.conference_demo.dto.RegisterRequest;
import com.facilization.conference_demo.services.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // ✅ ADD THIS
    @GetMapping("/test")
    public String test() {
        return "Authenticated successfully!";
    }

}