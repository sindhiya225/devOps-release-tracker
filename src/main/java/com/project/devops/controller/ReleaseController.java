package com.project.devops.controller;

import com.project.devops.dto.PageResponse;
import com.project.devops.dto.ReleaseCreateRequest;
import com.project.devops.dto.ReleaseResponse;
import com.project.devops.dto.ReleaseStatusUpdateRequest;
import com.project.devops.model.ReleaseStatus;
import com.project.devops.service.ReleaseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/releases")
public class ReleaseController {

    private final ReleaseService releaseService;

    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    @PostMapping
    public ResponseEntity<ReleaseResponse> createRelease(@Valid @RequestBody ReleaseCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(releaseService.createRelease(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReleaseResponse> updateReleaseStatus(
            @PathVariable Long id,
            @Valid @RequestBody ReleaseStatusUpdateRequest request
    ) {
        return ResponseEntity.ok(releaseService.updateReleaseStatus(id, request));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<PageResponse<ReleaseResponse>> getReleasesByProject(
            @PathVariable Long projectId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(releaseService.getReleasesByProject(projectId, page, size));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<PageResponse<ReleaseResponse>> getReleasesByStatus(
            @PathVariable ReleaseStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(releaseService.getReleasesByStatus(status, page, size));
    }
}
