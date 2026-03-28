package org.example.bad;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Issue {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String type;
    private Long assigneeId;
    private Long reporterId;
    private Long projectId;
    private LocalDateTime createdAt;
    private List<String> comments;
    private List<String> emailLog;

    public Issue(Long id, String title, String description, String type) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.status = "OPEN";
        this.priority = "MEDIUM";
        this.createdAt = LocalDateTime.now();
        this.comments = new ArrayList<>();
        this.emailLog = new ArrayList<>();
    }

    public void saveToDatabase() {
        System.out.println("INSERT INTO issues VALUES (" + id + ", '" + title + "', '" + description + "')");
    }

    public void updateInDatabase() {
        System.out.println("UPDATE issues SET title='" + title + "', status='" + status + "' WHERE id=" + id);
    }

    public void deleteFromDatabase() {
        System.out.println("DELETE FROM issues WHERE id=" + id);
    }

    public void sendEmailNotification(String recipientEmail) {
        String emailBody = "Issue " + id + " has been updated\nTitle: " + title + "\nStatus: " + status;
        System.out.println("Sending email to: " + recipientEmail);
        System.out.println(emailBody);
        emailLog.add("Email sent to " + recipientEmail + " at " + LocalDateTime.now());
    }

    public void sendSlackNotification(String channel) {
        System.out.println("Posting to Slack channel: " + channel);
        System.out.println("Issue #" + id + " - " + title + " [" + status + "]");
    }

    public void changeStatus(String newStatus) {
        if (newStatus.equals("CLOSED") && !status.equals("IN_PROGRESS")) {
            System.out.println("Cannot close issue that is not in progress!");
            return;
        }
        
        this.status = newStatus;
        updateInDatabase();
        
        if (assigneeId != null) {
            String assigneeEmail = getUserEmailById(assigneeId);
            sendEmailNotification(assigneeEmail);
        }
    }

    public void assignTo(Long userId) {
        this.assigneeId = userId;
        updateInDatabase();
        
        String userEmail = getUserEmailById(userId);
        sendEmailNotification(userEmail);
        sendSlackNotification("#assignments");
    }

    public void addComment(String comment, Long userId) {
        String userEmail = getUserEmailById(userId);
        comments.add("[" + LocalDateTime.now() + "] " + userEmail + ": " + comment);
        updateInDatabase();
    }

    public String exportToJson() {
        return "{ \"id\": " + id + ", \"title\": \"" + title + "\", \"status\": \"" + status + "\" }";
    }

    public String exportToXml() {
        return "<issue><id>" + id + "</id><title>" + title + "</title><status>" + status + "</status></issue>";
    }

    public String exportToCsv() {
        return id + "," + title + "," + status + "," + priority;
    }

    public void generateReport() {
        System.out.println("=== Issue Report ===");
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Status: " + status);
        System.out.println("Priority: " + priority);
        System.out.println("Comments: " + comments.size());
        System.out.println("==================");
    }

    public void calculateMetrics() {
        long daysSinceCreation = java.time.temporal.ChronoUnit.DAYS.between(createdAt, LocalDateTime.now());
        System.out.println("Issue age: " + daysSinceCreation + " days");
        System.out.println("Number of comments: " + comments.size());
    }

    private String getUserEmailById(Long userId) {
        return "user" + userId + "@example.com";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        updateInDatabase();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getType() {
        return type;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public List<String> getComments() {
        return comments;
    }
}
