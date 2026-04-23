package com.project.devops.repository;

import com.project.devops.model.Release;
import com.project.devops.model.ReleaseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReleaseRepository extends JpaRepository<Release, Long> {

    @EntityGraph(attributePaths = {"project", "createdBy"})
    Page<Release> findByProjectIdOrderByReleaseDateDesc(Long projectId, Pageable pageable);

    @EntityGraph(attributePaths = {"project", "createdBy"})
    Page<Release> findByStatusOrderByReleaseDateDesc(ReleaseStatus status, Pageable pageable);
}
