package org.example.good.report;

/**
 * ISP: reporting is a separate concern with its own interface.
 * DIP: consumers depend on this abstraction.
 */
public interface ReportService {

    void generateProjectReport(Long projectId);

    void generateIssueReport(Long issueId);
}
