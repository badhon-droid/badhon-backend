package com.banglagym.gym.dto;

// Matches the Android app's LoginResponse: token, email, name, role.
public record AuthResponse(
        String token,
        String email,
        String name,
        String role
) {}
