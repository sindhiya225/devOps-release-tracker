package com.project.devops.dto;

import com.project.devops.model.ReleaseStatus;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record ReleaseResponse(
        Long id,
        String version,
        ReleaseStatus status,
        LocalDate releaseDate,
        String description,
        OffsetDateTime createdAt,
        Long projectId,
        String projectName,
        UserResponse createdBy
) {
}
