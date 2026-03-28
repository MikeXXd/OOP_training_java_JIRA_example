package org.example.good.domain;

import org.example.good.domain.enums.UserRole;

/**
 * SRP: pure domain entity — only user state and role-based permission queries.
 * No persistence, no email, no notification logic.
 */
public class User {

    private final Long id;
    private String name;
    private String email;
    private UserRole role;

    public User(Long id, String name, String email, UserRole role) {
        this.id    = id;
        this.name  = name;
        this.email = email;
        this.role  = role;
    }

    public boolean canDeleteIssue() {
        return role.canDeleteIssue();
    }

    public boolean canEditIssue() {
        return role.canEditIssue();
    }

    public boolean canViewIssue() {
        return role.canViewIssue();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', role=" + role + "}";
    }
}
