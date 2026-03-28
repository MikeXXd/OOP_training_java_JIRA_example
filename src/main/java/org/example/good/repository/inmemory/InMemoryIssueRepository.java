package org.example.good.repository.inmemory;

import org.example.good.domain.Issue;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.repository.IssueRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * OCP / DIP: swap this for a JPA or JDBC implementation without changing any service.
 */
public class InMemoryIssueRepository implements IssueRepository {

    private final Map<Long, Issue> store = new LinkedHashMap<>();

    @Override
    public Issue save(Issue issue) {
        store.put(issue.getId(), issue);
        System.out.println("[IssueRepository] Saved " + issue);
        return issue;
    }

    @Override
    public Optional<Issue> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Issue> findByProjectId(Long projectId) {
        return store.values().stream()
                .filter(i -> projectId.equals(i.getProjectId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Issue> findByStatus(IssueStatus status) {
        return store.values().stream()
                .filter(i -> i.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Issue> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
        System.out.println("[IssueRepository] Deleted issue id=" + id);
    }
}
