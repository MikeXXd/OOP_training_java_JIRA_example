package org.example.good.domain;

import org.example.good.domain.enums.IssuePriority;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SRP: pure domain entity with encapsulated business rules only.
 * No persistence, no notification, no export, no report logic.
 *
 * Business rules live here as they are intrinsic to the domain:
 *   - An issue can only be CLOSED from IN_PROGRESS.
 *   - An issue can only move to IN_PROGRESS from OPEN.
 */
public class Issue {

    private final Long id;
    private String title;
    private String description;
    private IssueStatus status;
    private IssuePriority priority;
    private final IssueType type;
    private Long assigneeId;
    private final Long reporterId;
    private Long projectId;
    private final LocalDateTime createdAt;
    private final List<Comment> comments;

    public Issue(Long id, String title, String description, IssueType type,
                 Long reporterId, Long projectId) {
        this.id          = id;
        this.title       = title;
        this.description = description;
        this.type        = type;
        this.reporterId  = reporterId;
        this.projectId   = projectId;
        this.status      = IssueStatus.OPEN;
        this.priority    = IssuePriority.MEDIUM;
        this.createdAt   = LocalDateTime.now();
        this.comments    = new ArrayList<>();
    }

    /**
     * Domain rule: only valid status transitions are allowed.
     */
    public void transitionTo(IssueStatus newStatus) {
        if (newStatus == IssueStatus.IN_PROGRESS && status != IssueStatus.OPEN) {
            throw new IllegalStateException(
                "Issue can only move to IN_PROGRESS from OPEN, current status: " + status);
        }
        if (newStatus == IssueStatus.CLOSED && status != IssueStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                "Issue can only be CLOSED from IN_PROGRESS, current status: " + status);
        }
        this.status = newStatus;
    }

    public void assignTo(Long userId) {
        this.assigneeId = userId;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public long ageInDays() {
        return ChronoUnit.DAYS.between(createdAt, LocalDateTime.now());
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public IssuePriority getPriority() {
        return priority;
    }

    public void setPriority(IssuePriority priority) {
        this.priority = priority;
    }

    public IssueType getType() {
        return type;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public Long getReporterId() {
        return reporterId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Comment> getComments() {
        return Collections.unmodifiableList(comments);
    }

    @Override
    public String toString() {
        return "Issue{id=" + id + ", title='" + title + "', status=" + status + ", type=" + type + "}";
    }
}
