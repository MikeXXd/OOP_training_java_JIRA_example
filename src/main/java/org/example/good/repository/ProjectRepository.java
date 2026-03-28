package org.example.good.repository;

import org.example.good.domain.Project;

import java.util.List;
import java.util.Optional;

/**
 * DIP: high-level services depend on this abstraction, not on a concrete store.
 * ISP: contains only project-related data access methods.
 */
public interface ProjectRepository {

    Project save(Project project);

    Optional<Project> findById(Long id);

    List<Project> findAll();

    void delete(Long id);
}
