package org.example.good.domain;

import java.time.LocalDateTime;

/**
 * Immutable value object — a comment on an issue.
 */
public class Comment {

    private final Long authorId;
    private final String content;
    private final LocalDateTime createdAt;

    public Comment(Long authorId, String content) {
        this.authorId  = authorId;
        this.content   = content;
        this.createdAt = LocalDateTime.now();
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "[" + createdAt + "] author=" + authorId + ": " + content;
    }
}
