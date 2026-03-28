package org.example.good.service.impl;

import org.example.good.domain.Comment;
import org.example.good.domain.Issue;
import org.example.good.domain.User;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;
import org.example.good.notification.NotificationService;
import org.example.good.repository.IssueRepository;
import org.example.good.repository.UserRepository;
import org.example.good.service.IssueService;
import org.example.good.service.id.IdGenerator;

import java.util.List;
import java.util.Optional;

/**
 * SRP: orchestrates issue lifecycle only. DIP: all dependencies are abstractions injected via constructor. OCP: new notification channels work automatically via the injected list.
 */
public class IssueServiceImpl implements IssueService {

  private final IssueRepository issueRepository;
  private final UserRepository userRepository;
  private final List<NotificationService> notificationServices;
  private final IdGenerator idGenerator;

  public IssueServiceImpl(IssueRepository issueRepository,
      UserRepository userRepository,
      List<NotificationService> notificationServices,
      IdGenerator idGenerator) {
    this.issueRepository = issueRepository;
    this.userRepository = userRepository;
    this.notificationServices = notificationServices;
    this.idGenerator = idGenerator;
  }

  @Override
  public Issue createIssue(String title, String description, IssueType type,
      Long projectId, Long reporterId) {
    User reporter = userRepository.findById(reporterId)
        .orElseThrow(() -> new IllegalArgumentException("Reporter not found: " + reporterId));

    Issue issue = new Issue(idGenerator.nextId(), title, description,
        type, reporterId, projectId);
    issueRepository.save(issue);

    notifyAll(reporter.getEmail(), "Issue created", "Issue '" + title + "' has been created.");

    return issue;
  }

  @Override
  public void assignIssue(Long issueId, Long assigneeId) {
    Issue issue = issueRepository.findById(issueId)
        .orElseThrow(() -> new IllegalArgumentException("Issue not found: " + issueId));
    String assigneeEmail = userRepository.findById(assigneeId)
        .map(assignee -> assignee.getEmail())
        .orElseThrow(() -> new IllegalArgumentException("Assignee not found: " + assigneeId));

    issue.assignTo(assigneeId);
    issueRepository.save(issue);
    notifyAll(assigneeEmail, "Issue assigned", "Issue '" + issue.getTitle() + "' has been assigned to you.");
  }

  @Override
  public void changeStatus(Long issueId, IssueStatus newStatus) {
    Issue issue = issueRepository.findById(issueId)
        .orElseThrow(() -> new IllegalArgumentException("Issue not found: " + issueId));

    issue.transitionTo(newStatus);
    issueRepository.save(issue);

    Long targetId = issue.getAssigneeId() != null
        ? issue.getAssigneeId()
        : issue.getReporterId();
    String targetEmail = userRepository.findById(targetId)
        .map(user -> user.getEmail())
        .orElseThrow(() -> new IllegalArgumentException("Target user not found: " + targetId));
    notifyAll(targetEmail, "Issue status changed", "Issue '" + issue.getTitle() + "' is now " + newStatus + ".");
  }

  @Override
  public void addComment(Long issueId, String content, Long authorId) {
    Issue issue = issueRepository.findById(issueId)
        .orElseThrow(() -> new IllegalArgumentException("Issue not found: " + issueId));
    userRepository.findById(authorId)
        .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
    issue.addComment(new Comment(authorId, content));
    issueRepository.save(issue);
  }

  @Override
  public Optional<Issue> findById(Long id) {
    return issueRepository.findById(id);
  }

  @Override
  public List<Issue> findByProject(Long projectId) {
    return issueRepository.findByProjectId(projectId);
  }

  @Override
  public void deleteIssue(Long issueId) {
    issueRepository.delete(issueId);
  }

  private void notifyAll(String recipient, String subject, String message) {
    for (NotificationService service : notificationServices) {
      service.notify(recipient, subject, message);
    }
  }
}
