package org.example.good.service.impl;

import org.example.good.domain.Issue;
import org.example.good.domain.Project;
import org.example.good.domain.User;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;
import org.example.good.domain.enums.UserRole;
import org.example.good.notification.NotificationService;
import org.example.good.repository.IssueRepository;
import org.example.good.repository.ProjectRepository;
import org.example.good.repository.UserRepository;
import org.example.good.repository.inmemory.InMemoryIssueRepository;
import org.example.good.repository.inmemory.InMemoryProjectRepository;
import org.example.good.repository.inmemory.InMemoryUserRepository;
import org.example.good.service.id.AtomicIdGenerator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServiceHardeningTest {

    private static final List<NotificationService> NOTIFICATIONS =
            List.of((recipient, subject, message) -> {
            });

    @Test
    void issueServiceThrowsWhenAssigningUnknownIssue() {
        IssueRepository issueRepository = new InMemoryIssueRepository();
        UserRepository userRepository = new InMemoryUserRepository();
        IssueServiceImpl issueService = new IssueServiceImpl(
                issueRepository,
                userRepository,
                NOTIFICATIONS,
                new AtomicIdGenerator(1L)
        );

        User assignee = new User(1L, "Dev", "dev@example.com", UserRole.DEVELOPER);
        userRepository.save(assignee);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> issueService.assignIssue(999L, assignee.getId())
        );
        assertEquals("Issue not found: 999", ex.getMessage());
    }

    @Test
    void projectServiceThrowsWhenAddingUnknownUser() {
        ProjectRepository projectRepository = new InMemoryProjectRepository();
        UserRepository userRepository = new InMemoryUserRepository();
        ProjectServiceImpl projectService = new ProjectServiceImpl(
                projectRepository,
                userRepository,
                NOTIFICATIONS,
                new AtomicIdGenerator(1L)
        );

        User owner = new User(7L, "Owner", "owner@example.com", UserRole.ADMIN);
        userRepository.save(owner);
        Project project = projectService.createProject("Sample", "SMP", owner.getId());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> projectService.addMember(project.getId(), 1234L)
        );
        assertEquals("User not found: 1234", ex.getMessage());
    }

    @Test
    void userServiceThrowsWhenUpdatingUnknownUser() {
        UserServiceImpl userService = new UserServiceImpl(
                new InMemoryUserRepository(),
                NOTIFICATIONS,
                new AtomicIdGenerator(1L)
        );

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> userService.updateUser(42L, "New", "new@example.com")
        );
        assertEquals("User not found: 42", ex.getMessage());
    }

    @Test
    void issueStatusHappyPathStillWorks() {
        IssueRepository issueRepository = new InMemoryIssueRepository();
        UserRepository userRepository = new InMemoryUserRepository();

        IssueServiceImpl issueService = new IssueServiceImpl(
                issueRepository,
                userRepository,
                NOTIFICATIONS,
                new AtomicIdGenerator(100L)
        );

        User reporter = new User(5L, "Reporter", "reporter@example.com", UserRole.ADMIN);
        userRepository.save(reporter);

        Issue issue = issueService.createIssue(
                "Title",
                "Description",
                IssueType.BUG,
                10L,
                reporter.getId()
        );

        assertDoesNotThrow(() -> issueService.changeStatus(issue.getId(), IssueStatus.IN_PROGRESS));
        assertDoesNotThrow(() -> issueService.changeStatus(issue.getId(), IssueStatus.CLOSED));
    }
}
