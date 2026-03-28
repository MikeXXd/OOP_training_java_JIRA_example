package org.example.good.export;

import org.example.good.domain.Issue;

public class JsonIssueExporter implements IssueExporter {

    @Override
    public String export(Issue issue) {
        return "{"
                + "\"id\":" + issue.getId()
                + ",\"title\":\"" + issue.getTitle() + "\""
                + ",\"status\":\"" + issue.getStatus() + "\""
                + ",\"priority\":\"" + issue.getPriority() + "\""
                + ",\"type\":\"" + issue.getType() + "\""
                + "}";
    }

    @Override
    public String getFormat() {
        return "JSON";
    }
}
