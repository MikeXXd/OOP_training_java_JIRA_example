package org.example.good.repository;

import org.example.good.domain.User;

import java.util.List;
import java.util.Optional;

/**
 * DIP: high-level services depend on this abstraction, not on a concrete store.
 * ISP: contains only user-related data access methods.
 */
public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    List<User> findAll();

    void delete(Long id);
}
