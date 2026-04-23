package com.project.devops.dto;

public record AuthResponse(
        String token,
        UserResponse user
) {
}
