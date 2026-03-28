package org.example.good.domain.enums;

/**
 * LSP demonstration: every UserRole value is substitutable wherever UserRole is required.
 * Permission logic lives inside the type — no external string comparisons needed.
 */
public enum UserRole {

    ADMIN {
        @Override public boolean canDeleteIssue() { return true; }
        @Override public boolean canEditIssue()   { return true; }
    },
    PROJECT_MANAGER {
        @Override public boolean canDeleteIssue() { return true; }
        @Override public boolean canEditIssue()   { return true; }
    },
    DEVELOPER {
        @Override public boolean canDeleteIssue() { return false; }
        @Override public boolean canEditIssue()   { return true; }
    },
    VIEWER {
        @Override public boolean canDeleteIssue() { return false; }
        @Override public boolean canEditIssue()   { return false; }
    };

    public abstract boolean canDeleteIssue();
    public abstract boolean canEditIssue();

    public boolean canViewIssue() {
        return true;
    }
}
