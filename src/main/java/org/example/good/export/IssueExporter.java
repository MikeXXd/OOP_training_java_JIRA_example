package org.example.good.export;

import org.example.good.domain.Issue;

/**
 * OCP / DIP: new export formats (PDF, YAML…) are added by implementing this interface.
 * No modification to Issue or any service is required.
 */
public interface IssueExporter {

    String export(Issue issue);

    String getFormat();
}
