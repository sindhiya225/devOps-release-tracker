package com.project.devops.dto;

import java.util.Set;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        Set<UserResponse> assignedUsers
) {
}
