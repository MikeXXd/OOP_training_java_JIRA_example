package org.example.good.service.impl;

import org.example.good.domain.Project;
import org.example.good.notification.NotificationService;
import org.example.good.repository.ProjectRepository;
import org.example.good.repository.UserRepository;
import org.example.good.service.ProjectService;
import org.example.good.service.id.IdGenerator;

import java.util.List;
import java.util.Optional;

/**
 * SRP: orchestrates project creation and membership only.
 * DIP: all dependencies are abstractions injected via constructor.
 */
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final List<NotificationService> notificationServices;
    private final IdGenerator idGenerator;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              UserRepository userRepository,
                              List<NotificationService> notificationServices,
                              IdGenerator idGenerator) {
        this.projectRepository    = projectRepository;
        this.userRepository       = userRepository;
        this.notificationServices = notificationServices;
        this.idGenerator          = idGenerator;
    }

    @Override
    public Project createProject(String name, String key, Long ownerId) {
        String ownerEmail = userRepository.findById(ownerId)
                .map(owner -> owner.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Owner not found: " + ownerId));

        Project project = new Project(idGenerator.nextId(), name, key, ownerId);
        projectRepository.save(project);
        notifyAll(ownerEmail, "Project created", "Project '" + name + "' has been created and you are the owner.");

        return project;
    }

    @Override
    public void addMember(Long projectId, Long userId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        String userEmail = userRepository.findById(userId)
                .map(user -> user.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        project.addMember(userId);
        projectRepository.save(project);
        notifyAll(userEmail, "Added to project", "You have been added to project '" + project.getName() + "'.");
    }

    @Override
    public Optional<Project> findById(Long id) {
        return projectRepository.findById(id);
    }

    private void notifyAll(String recipient, String subject, String message) {
        for (NotificationService service : notificationServices) {
            service.notify(recipient, subject, message);
        }
    }
}
