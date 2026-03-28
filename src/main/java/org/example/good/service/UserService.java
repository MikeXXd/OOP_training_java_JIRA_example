package org.example.good.service;

import org.example.good.domain.User;
import org.example.good.domain.enums.UserRole;

import java.util.Optional;

/**
 * ISP: only user-related operations.
 */
public interface UserService {

    User createUser(String name, String email, UserRole role);

    Optional<User> findById(Long id);

    void updateUser(Long userId, String name, String email);
}
