package org.example.good.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SRP: pure domain entity — only project state and member/issue management.
 * No persistence, no notification logic.
 */
public class Project {

    private final Long id;
    private String name;
    private String key;
    private final Long ownerId;
    private final List<Long> memberIds;
    private final List<Long> issueIds;

    public Project(Long id, String name, String key, Long ownerId) {
        this.id        = id;
        this.name      = name;
        this.key       = key;
        this.ownerId   = ownerId;
        this.memberIds = new ArrayList<>();
        this.issueIds  = new ArrayList<>();
    }

    public void addMember(Long userId) {
        if (!memberIds.contains(userId)) {
            memberIds.add(userId);
        }
    }

    public void removeMember(Long userId) {
        memberIds.remove(userId);
    }

    public void addIssue(Long issueId) {
        if (!issueIds.contains(issueId)) {
            issueIds.add(issueId);
        }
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
        return Collections.unmodifiableList(memberIds);
    }

    public List<Long> getIssueIds() {
        return Collections.unmodifiableList(issueIds);
    }

    @Override
    public String toString() {
        return "Project{id=" + id + ", name='" + name + "', key='" + key + "'}";
    }
}
