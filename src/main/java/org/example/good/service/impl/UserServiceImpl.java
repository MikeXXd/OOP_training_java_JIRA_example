package org.example.good.service.impl;

import org.example.good.domain.User;
import org.example.good.domain.enums.UserRole;
import org.example.good.notification.NotificationService;
import org.example.good.repository.UserRepository;
import org.example.good.service.UserService;
import org.example.good.service.id.IdGenerator;

import java.util.List;
import java.util.Optional;

/**
 * SRP: orchestrates user creation and updates only.
 * DIP: all dependencies are abstractions injected via constructor.
 */
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final List<NotificationService> notificationServices;
    private final IdGenerator idGenerator;

    public UserServiceImpl(UserRepository userRepository,
                           List<NotificationService> notificationServices,
                           IdGenerator idGenerator) {
        this.userRepository       = userRepository;
        this.notificationServices = notificationServices;
        this.idGenerator          = idGenerator;
    }

    @Override
    public User createUser(String name, String email, UserRole role) {
        User user = new User(idGenerator.nextId(), name, email, role);
        userRepository.save(user);
        notifyAll(email, "Welcome!", "Hi " + name + ", your account has been created with role " + role + ".");
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public void updateUser(Long userId, String name, String email) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        user.setName(name);
        user.setEmail(email);
        userRepository.save(user);
    }

    private void notifyAll(String recipient, String subject, String message) {
        for (NotificationService service : notificationServices) {
            service.notify(recipient, subject, message);
        }
    }
}
