package org.example.good.domain;

import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IssueTest {

    @Test
    void cannotCloseIssueDirectlyFromOpen() {
        Issue issue = new Issue(1L, "Title", "Description", IssueType.TASK, 10L, 20L);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> issue.transitionTo(IssueStatus.CLOSED)
        );

        assertEquals(
                "Issue can only be CLOSED from IN_PROGRESS, current status: OPEN",
                ex.getMessage()
        );
    }
}
