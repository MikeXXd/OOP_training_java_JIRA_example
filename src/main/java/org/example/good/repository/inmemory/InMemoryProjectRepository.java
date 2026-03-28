package org.example.good.repository.inmemory;

import org.example.good.domain.Project;
import org.example.good.repository.ProjectRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryProjectRepository implements ProjectRepository {

    private final Map<Long, Project> store = new LinkedHashMap<>();

    @Override
    public Project save(Project project) {
        store.put(project.getId(), project);
        System.out.println("[ProjectRepository] Saved " + project);
        return project;
    }

    @Override
    public Optional<Project> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Project> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
        System.out.println("[ProjectRepository] Deleted project id=" + id);
    }
}
