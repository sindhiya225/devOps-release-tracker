package com.project.devops.dto;

import com.project.devops.model.Role;

public record UserResponse(
        Long id,
        String name,
        String email,
        Role role
) {
}
