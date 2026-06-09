package com.banglagym.gym.dto;

public record RegisterRequest(
        String gymName,
        String ownerName,
        String email,
        String phone,
        String password
) {}
