package org.example.bad;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Long id;
    private String name;
    private String email;
    private String role;
    private List<Long> assignedIssueIds;

    public User(Long id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.assignedIssueIds = new ArrayList<>();
    }

    public void saveToDatabase() {
        System.out.println("INSERT INTO users VALUES (" + id + ", '" + name + "', '" + email + "', '" + role + "')");
    }

    public void updateInDatabase() {
        System.out.println("UPDATE users SET name='" + name + "', email='" + email + "' WHERE id=" + id);
    }

    public void deleteFromDatabase() {
        System.out.println("DELETE FROM users WHERE id=" + id);
    }

    public void assignIssue(Long issueId) {
        assignedIssueIds.add(issueId);
        System.out.println("UPDATE issues SET assignee_id=" + id + " WHERE id=" + issueId);
    }

    public boolean canDeleteIssue() {
        return role.equals("ADMIN") || role.equals("PROJECT_MANAGER");
    }

    public boolean canEditIssue() {
        return role.equals("ADMIN") || role.equals("PROJECT_MANAGER") || role.equals("DEVELOPER");
    }

    public boolean canViewIssue() {
        return true;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Long> getAssignedIssueIds() {
        return assignedIssueIds;
    }
}
