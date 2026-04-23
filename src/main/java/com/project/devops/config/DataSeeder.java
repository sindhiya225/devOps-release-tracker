package com.project.devops.config;

import com.project.devops.model.Project;
import com.project.devops.model.Release;
import com.project.devops.model.ReleaseStatus;
import com.project.devops.model.Role;
import com.project.devops.model.User;
import com.project.devops.repository.ProjectRepository;
import com.project.devops.repository.ReleaseRepository;
import com.project.devops.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.LinkedHashSet;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ReleaseRepository releaseRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(
            UserRepository userRepository,
            ProjectRepository projectRepository,
            ReleaseRepository releaseRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.releaseRepository = releaseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User admin = new User();
        admin.setName("Release Admin");
        admin.setEmail("admin@devops.com");
        admin.setPassword(passwordEncoder.encode("Admin@123"));
        admin.setRole(Role.ADMIN);

        User developer = new User();
        developer.setName("Platform Developer");
        developer.setEmail("developer@devops.com");
        developer.setPassword(passwordEncoder.encode("Developer@123"));
        developer.setRole(Role.DEVELOPER);

        admin = userRepository.save(admin);
        developer = userRepository.save(developer);

        Project project = new Project();
        project.setName("Payment Service");
        project.setDescription("Tracks release readiness and production deployments for the payment platform.");
        project.setAssignedUsers(new LinkedHashSet<>(java.util.Set.of(admin, developer)));
        project = projectRepository.save(project);

        Release release = new Release();
        release.setVersion("v1.0.0");
        release.setStatus(ReleaseStatus.IN_PROGRESS);
        release.setReleaseDate(LocalDate.now().plusDays(7));
        release.setDescription("Initial production rollout with payment gateway retry improvements.");
        release.setCreatedAt(OffsetDateTime.now());
        release.setProject(project);
        release.setCreatedBy(admin);
        releaseRepository.save(release);
    }
}
