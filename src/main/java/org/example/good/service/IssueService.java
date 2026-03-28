package org.example.good.service;

import org.example.good.domain.Issue;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;

import java.util.List;
import java.util.Optional;

/**
 * ISP: only issue-related operations.
 */
public interface IssueService {

    Issue createIssue(String title, String description, IssueType type,
                      Long projectId, Long reporterId);

    void assignIssue(Long issueId, Long assigneeId);

    void changeStatus(Long issueId, IssueStatus newStatus);

    void addComment(Long issueId, String content, Long authorId);

    Optional<Issue> findById(Long id);

    List<Issue> findByProject(Long projectId);

    void deleteIssue(Long issueId);
}
