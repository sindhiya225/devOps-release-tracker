package com.project.devops.dto;

import com.project.devops.model.ReleaseStatus;
import jakarta.validation.constraints.NotNull;

public record ReleaseStatusUpdateRequest(
        @NotNull(message = "Status is required")
        ReleaseStatus status
) {
}
