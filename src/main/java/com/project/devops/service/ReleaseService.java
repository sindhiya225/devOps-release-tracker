package com.project.devops.service;

import com.project.devops.dto.PageResponse;
import com.project.devops.dto.ReleaseCreateRequest;
import com.project.devops.dto.ReleaseResponse;
import com.project.devops.dto.ReleaseStatusUpdateRequest;
import com.project.devops.exception.UnauthorizedOperationException;
import com.project.devops.model.Project;
import com.project.devops.model.Release;
import com.project.devops.model.ReleaseStatus;
import com.project.devops.model.User;
import com.project.devops.repository.ReleaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class ReleaseService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseService.class);

    private final ReleaseRepository releaseRepository;
    private final ProjectService projectService;
    private final UserService userService;

    public ReleaseService(ReleaseRepository releaseRepository, ProjectService projectService, UserService userService) {
        this.releaseRepository = releaseRepository;
        this.projectService = projectService;
        this.userService = userService;
    }

    @Transactional
    public ReleaseResponse createRelease(ReleaseCreateRequest request) {
        Project project = projectService.getProjectEntity(request.projectId());
        User createdBy = userService.getUserEntity(request.createdByUserId());

        boolean userAssignedToProject = project.getAssignedUsers().stream()
                .anyMatch(user -> user.getId().equals(createdBy.getId()));

        if (!userAssignedToProject) {
            throw new UnauthorizedOperationException("Release creator must be assigned to the selected project");
        }

        Release release = new Release();
        release.setVersion(request.version());
        release.setStatus(request.status());
        release.setReleaseDate(request.releaseDate());
        release.setDescription(request.description());
        release.setCreatedAt(OffsetDateTime.now());
        release.setProject(project);
        release.setCreatedBy(createdBy);

        Release savedRelease = releaseRepository.save(release);
        LOGGER.info("Created release {} for project {}", savedRelease.getVersion(), project.getName());
        return toResponse(savedRelease);
    }

    @Transactional
    public ReleaseResponse updateReleaseStatus(Long releaseId, ReleaseStatusUpdateRequest request) {
        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new com.project.devops.exception.ResourceNotFoundException("Release not found with id: " + releaseId));

        release.setStatus(request.status());
        Release updatedRelease = releaseRepository.save(release);
        LOGGER.info("Updated release {} status to {}", updatedRelease.getVersion(), updatedRelease.getStatus());
        return toResponse(updatedRelease);
    }

    @Transactional(readOnly = true)
    public PageResponse<ReleaseResponse> getReleasesByProject(Long projectId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "releaseDate"));
        Page<ReleaseResponse> responsePage = releaseRepository.findByProjectIdOrderByReleaseDateDesc(projectId, pageable)
                .map(this::toResponse);
        return toPageResponse(responsePage);
    }

    @Transactional(readOnly = true)
    public PageResponse<ReleaseResponse> getReleasesByStatus(ReleaseStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "releaseDate"));
        Page<ReleaseResponse> responsePage = releaseRepository.findByStatusOrderByReleaseDateDesc(status, pageable)
                .map(this::toResponse);
        return toPageResponse(responsePage);
    }

    private PageResponse<ReleaseResponse> toPageResponse(Page<ReleaseResponse> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }

    private ReleaseResponse toResponse(Release release) {
        return new ReleaseResponse(
                release.getId(),
                release.getVersion(),
                release.getStatus(),
                release.getReleaseDate(),
                release.getDescription(),
                release.getCreatedAt(),
                release.getProject().getId(),
                release.getProject().getName(),
                userService.toResponse(release.getCreatedBy())
        );
    }
}
