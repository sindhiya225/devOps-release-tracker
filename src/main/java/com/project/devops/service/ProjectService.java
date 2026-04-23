package com.project.devops.service;

import com.project.devops.dto.ProjectCreateRequest;
import com.project.devops.dto.ProjectResponse;
import com.project.devops.dto.UserResponse;
import com.project.devops.exception.DuplicateResourceException;
import com.project.devops.exception.ResourceNotFoundException;
import com.project.devops.model.Project;
import com.project.devops.model.User;
import com.project.devops.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserService userService;

    public ProjectService(ProjectRepository projectRepository, UserService userService) {
        this.projectRepository = projectRepository;
        this.userService = userService;
    }

    @Transactional
    public ProjectResponse createProject(ProjectCreateRequest request) {
        if (projectRepository.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateResourceException("Project already exists with name: " + request.name());
        }

        Set<User> assignedUsers = request.assignedUserIds().stream()
                .map(userService::getUserEntity)
                .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));

        Project project = new Project();
        project.setName(request.name());
        project.setDescription(request.description());
        project.setAssignedUsers(assignedUsers);

        return toResponse(projectRepository.save(project));
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long id) {
        return toResponse(getProjectEntity(id));
    }

    @Transactional(readOnly = true)
    public Project getProjectEntity(Long id) {
        return projectRepository.findWithAssignedUsersById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    private ProjectResponse toResponse(Project project) {
        Set<UserResponse> assignedUsers = project.getAssignedUsers().stream()
                .map(userService::toResponse)
                .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));

        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                assignedUsers
        );
    }
}
