package com.project.devops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record ProjectCreateRequest(
        @NotBlank(message = "Project name is required")
        String name,
        @NotBlank(message = "Description is required")
        @Size(max = 1000, message = "Description must be at most 1000 characters")
        String description,
        @NotEmpty(message = "At least one assigned user is required")
        Set<Long> assignedUserIds
) {
}
