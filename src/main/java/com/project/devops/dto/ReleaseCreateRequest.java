package com.project.devops.dto;

import com.project.devops.model.ReleaseStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ReleaseCreateRequest(
        @NotBlank(message = "Version is required")
        String version,
        @NotNull(message = "Status is required")
        ReleaseStatus status,
        @NotNull(message = "Release date is required")
        @FutureOrPresent(message = "Release date cannot be in the past")
        LocalDate releaseDate,
        @NotBlank(message = "Description is required")
        @Size(max = 2000, message = "Description must be at most 2000 characters")
        String description,
        @NotNull(message = "Project id is required")
        Long projectId,
        @NotNull(message = "Created by user id is required")
        Long createdByUserId
) {
}
