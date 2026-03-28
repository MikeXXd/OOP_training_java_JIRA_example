package org.example.good.report;

import org.example.good.domain.Issue;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.repository.IssueRepository;
import org.example.good.repository.ProjectRepository;

import java.util.List;

/**
 * SRP: sole responsibility is generating reports.
 * DIP: depends on repository abstractions injected via constructor.
 */
public class ProjectReportService implements ReportService {

    private final ProjectRepository projectRepository;
    private final IssueRepository issueRepository;

    public ProjectReportService(ProjectRepository projectRepository,
                                IssueRepository issueRepository) {
        this.projectRepository = projectRepository;
        this.issueRepository   = issueRepository;
    }

    @Override
    public void generateProjectReport(Long projectId) {
        projectRepository.findById(projectId).ifPresent(project -> {
            List<Issue> issues = issueRepository.findByProjectId(projectId);

            long open       = issues.stream().filter(i -> i.getStatus() == IssueStatus.OPEN).count();
            long inProgress = issues.stream().filter(i -> i.getStatus() == IssueStatus.IN_PROGRESS).count();
            long closed     = issues.stream().filter(i -> i.getStatus() == IssueStatus.CLOSED).count();

            System.out.println("=== Project Report: " + project.getName() + " ===");
            System.out.println("Total issues  : " + issues.size());
            System.out.println("Open          : " + open);
            System.out.println("In Progress   : " + inProgress);
            System.out.println("Closed        : " + closed);
            System.out.println("================================================");
        });
    }

    @Override
    public void generateIssueReport(Long issueId) {
        issueRepository.findById(issueId).ifPresent(issue -> {
            System.out.println("=== Issue Report ===");
            System.out.println("ID       : " + issue.getId());
            System.out.println("Title    : " + issue.getTitle());
            System.out.println("Status   : " + issue.getStatus());
            System.out.println("Priority : " + issue.getPriority());
            System.out.println("Type     : " + issue.getType());
            System.out.println("Age      : " + issue.ageInDays() + " day(s)");
            System.out.println("Comments : " + issue.getComments().size());
            System.out.println("====================");
        });
    }
}
