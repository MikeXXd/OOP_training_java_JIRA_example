package org.example.bad;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private Long id;
    private String name;
    private String key;
    private Long ownerId;
    private List<Long> memberIds;
    private List<Long> issueIds;

    public Project(Long id, String name, String key, Long ownerId) {
        this.id = id;
        this.name = name;
        this.key = key;
        this.ownerId = ownerId;
        this.memberIds = new ArrayList<>();
        this.issueIds = new ArrayList<>();
    }

    public void saveToDatabase() {
        System.out.println("INSERT INTO projects VALUES (" + id + ", '" + name + "', '" + key + "', " + ownerId + ")");
    }

    public void updateInDatabase() {
        System.out.println("UPDATE projects SET name='" + name + "', key='" + key + "' WHERE id=" + id);
    }

    public void deleteFromDatabase() {
        System.out.println("DELETE FROM projects WHERE id=" + id);
    }

    public void addMember(Long userId) {
        memberIds.add(userId);
    }

    public void removeMember(Long userId) {
        memberIds.remove(userId);
    }

    public void addIssue(Long issueId) {
        issueIds.add(issueId);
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

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public List<Long> getMemberIds() {
        return memberIds;
    }

    public List<Long> getIssueIds() {
        return issueIds;
    }
}
