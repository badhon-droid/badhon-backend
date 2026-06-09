package com.banglagym.gym.controller;

import com.banglagym.gym.dto.AuthResponse;
import com.banglagym.gym.dto.LoginRequest;
import com.banglagym.gym.dto.RegisterRequest;
import com.banglagym.gym.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/api/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/api/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
