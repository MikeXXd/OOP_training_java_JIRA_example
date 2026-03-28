package org.example.good.repository;

import org.example.good.domain.Issue;
import org.example.good.domain.enums.IssueStatus;

import java.util.List;
import java.util.Optional;

/**
 * DIP: high-level services depend on this abstraction, not on a concrete store.
 * ISP: contains only issue-related data access methods.
 */
public interface IssueRepository {

    Issue save(Issue issue);

    Optional<Issue> findById(Long id);

    List<Issue> findByProjectId(Long projectId);

    List<Issue> findByStatus(IssueStatus status);

    List<Issue> findAll();

    void delete(Long id);
}
