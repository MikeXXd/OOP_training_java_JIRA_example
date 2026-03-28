package org.example.bad;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class IssueManager {
    private List<Issue> issues;
    private List<User> users;
    private List<Project> projects;
    private Long nextIssueId;
    private Long nextUserId;
    private Long nextProjectId;

    public IssueManager() {
        this.issues = new ArrayList<>();
        this.users = new ArrayList<>();
        this.projects = new ArrayList<>();
        this.nextIssueId = 1L;
        this.nextUserId = 1L;
        this.nextProjectId = 1L;
    }

    public Issue createIssue(String title, String description, String type, Long projectId, Long reporterId) {
        Issue issue = new Issue(nextIssueId++, title, description, type);
        issue.setProjectId(projectId);
        issue.saveToDatabase();
        
        sendEmailToProjectMembers(projectId, "New issue created: " + title);
        
        logActivity("Issue created: " + title);
        
        issues.add(issue);
        return issue;
    }

    public void updateIssue(Long issueId, String title, String description) {
        Issue issue = findIssueById(issueId);
        if (issue != null) {
            issue.setTitle(title);
            issue.setDescription(description);
            issue.updateInDatabase();
        }
    }

    public void deleteIssue(Long issueId) {
        Issue issue = findIssueById(issueId);
        if (issue != null) {
            issue.deleteFromDatabase();
            issues.remove(issue);
            logActivity("Issue deleted: " + issueId);
        }
    }

    public Issue findIssueById(Long id) {
        for (Issue issue : issues) {
            if (issue.getId().equals(id)) {
                return issue;
            }
        }
        return null;
    }

    public List<Issue> findIssuesByStatus(String status) {
        return issues.stream()
                .filter(i -> i.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    public List<Issue> findIssuesByProject(Long projectId) {
        return issues.stream()
                .filter(i -> i.getProjectId().equals(projectId))
                .collect(Collectors.toList());
    }

    public User createUser(String name, String email, String role) {
        User user = new User(nextUserId++, name, email, role);
        user.saveToDatabase();
        users.add(user);
        
        sendWelcomeEmail(email, name);
        
        return user;
    }

    public void updateUser(Long userId, String name, String email) {
        User user = findUserById(userId);
        if (user != null) {
            user.setName(name);
            user.setEmail(email);
            System.out.println("UPDATE users SET name='" + name + "', email='" + email + "' WHERE id=" + userId);
        }
    }

    public User findUserById(Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public Project createProject(String name, String key, Long ownerId) {
        Project project = new Project(nextProjectId++, name, key, ownerId);
        project.saveToDatabase();
        projects.add(project);
        
        sendEmailToProjectOwner(ownerId, "Project created: " + name);
        
        return project;
    }

    public void addUserToProject(Long projectId, Long userId) {
        Project project = findProjectById(projectId);
        User user = findUserById(userId);
        
        if (project != null && user != null) {
            project.addMember(userId);
            System.out.println("INSERT INTO project_members VALUES (" + projectId + ", " + userId + ")");
            
            sendEmailToUser(userId, "You have been added to project: " + project.getName());
        }
    }

    public Project findProjectById(Long id) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                return project;
            }
        }
        return null;
    }

    public void exportAllIssuesToJson(String filename) {
        System.out.println("Exporting to JSON file: " + filename);
        for (Issue issue : issues) {
            System.out.println(issue.exportToJson());
        }
    }

    public void exportAllIssuesToXml(String filename) {
        System.out.println("Exporting to XML file: " + filename);
        System.out.println("<issues>");
        for (Issue issue : issues) {
            System.out.println(issue.exportToXml());
        }
        System.out.println("</issues>");
    }

    public void generateProjectReport(Long projectId) {
        Project project = findProjectById(projectId);
        if (project == null) return;

        System.out.println("=== Project Report ===");
        System.out.println("Project: " + project.getName());
        
        List<Issue> projectIssues = findIssuesByProject(projectId);
        System.out.println("Total Issues: " + projectIssues.size());
        
        long openIssues = projectIssues.stream().filter(i -> i.getStatus().equals("OPEN")).count();
        long inProgressIssues = projectIssues.stream().filter(i -> i.getStatus().equals("IN_PROGRESS")).count();
        long closedIssues = projectIssues.stream().filter(i -> i.getStatus().equals("CLOSED")).count();
        
        System.out.println("Open: " + openIssues);
        System.out.println("In Progress: " + inProgressIssues);
        System.out.println("Closed: " + closedIssues);
        System.out.println("=====================");
    }

    private void sendEmailToProjectMembers(Long projectId, String message) {
        System.out.println("Sending email to project " + projectId + " members: " + message);
    }

    private void sendEmailToProjectOwner(Long ownerId, String message) {
        System.out.println("Sending email to owner " + ownerId + ": " + message);
    }

    private void sendEmailToUser(Long userId, String message) {
        System.out.println("Sending email to user " + userId + ": " + message);
    }

    private void sendWelcomeEmail(String email, String name) {
        System.out.println("Sending welcome email to: " + email);
        System.out.println("Welcome " + name + "!");
    }

    private void logActivity(String activity) {
        System.out.println("[LOG] " + activity);
    }

    public List<Issue> getIssues() {
        return issues;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Project> getProjects() {
        return projects;
    }
}
