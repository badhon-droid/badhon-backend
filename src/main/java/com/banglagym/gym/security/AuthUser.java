package com.banglagym.gym.security;

/** The logged-in user, attached to each authenticated request. */
public record AuthUser(Long userId, Long gymId, String role) {}
