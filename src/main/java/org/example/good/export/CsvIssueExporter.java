package org.example.good.export;

import org.example.good.domain.Issue;

public class CsvIssueExporter implements IssueExporter {

    @Override
    public String export(Issue issue) {
        return issue.getId() + ","
                + issue.getTitle() + ","
                + issue.getStatus() + ","
                + issue.getPriority() + ","
                + issue.getType();
    }

    @Override
    public String getFormat() {
        return "CSV";
    }
}
