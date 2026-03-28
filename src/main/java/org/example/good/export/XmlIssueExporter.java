package org.example.good.export;

import org.example.good.domain.Issue;

public class XmlIssueExporter implements IssueExporter {

    @Override
    public String export(Issue issue) {
        return "<issue>"
                + "<id>" + issue.getId() + "</id>"
                + "<title>" + issue.getTitle() + "</title>"
                + "<status>" + issue.getStatus() + "</status>"
                + "<priority>" + issue.getPriority() + "</priority>"
                + "<type>" + issue.getType() + "</type>"
                + "</issue>";
    }

    @Override
    public String getFormat() {
        return "XML";
    }
}
