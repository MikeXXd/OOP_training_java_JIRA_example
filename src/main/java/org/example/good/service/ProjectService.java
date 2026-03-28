package org.example.good.service;

import org.example.good.domain.Project;

import java.util.Optional;

/**
 * ISP: only project-related operations.
 */
public interface ProjectService {

    Project createProject(String name, String key, Long ownerId);

    void addMember(Long projectId, Long userId);

    Optional<Project> findById(Long id);
}
