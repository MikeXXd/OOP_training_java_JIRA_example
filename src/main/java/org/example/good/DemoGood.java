package org.example.good;

import org.example.good.domain.Issue;
import org.example.good.domain.Project;
import org.example.good.domain.User;
import org.example.good.domain.enums.IssueStatus;
import org.example.good.domain.enums.IssueType;
import org.example.good.domain.enums.UserRole;
import org.example.good.export.CsvIssueExporter;
import org.example.good.export.IssueExporter;
import org.example.good.export.JsonIssueExporter;
import org.example.good.export.XmlIssueExporter;
import org.example.good.notification.EmailNotificationService;
import org.example.good.notification.NotificationService;
import org.example.good.notification.SlackNotificationService;
import org.example.good.report.ProjectReportService;
import org.example.good.report.ReportService;
import org.example.good.repository.IssueRepository;
import org.example.good.repository.ProjectRepository;
import org.example.good.repository.UserRepository;
import org.example.good.repository.inmemory.InMemoryIssueRepository;
import org.example.good.repository.inmemory.InMemoryProjectRepository;
import org.example.good.repository.inmemory.InMemoryUserRepository;
import org.example.good.service.IssueService;
import org.example.good.service.ProjectService;
import org.example.good.service.UserService;
import org.example.good.service.id.AtomicIdGenerator;
import org.example.good.service.id.IdGenerator;
import org.example.good.service.impl.IssueServiceImpl;
import org.example.good.service.impl.ProjectServiceImpl;
import org.example.good.service.impl.UserServiceImpl;

import java.util.Arrays;
import java.util.List;

/**
 * Manual Dependency Injection (composition root).
 *
 * Nothing here is hard-coded inside a service — every dependency is an interface
 * assembled once at startup.  To swap Email for SMS, replace one line.
 */
public class DemoGood {

    public static void main(String[] args) {

        // ── Repositories (DIP: services never reference these concrete types) ──
        UserRepository    userRepo    = new InMemoryUserRepository();
        ProjectRepository projectRepo = new InMemoryProjectRepository();
        IssueRepository   issueRepo   = new InMemoryIssueRepository();

        // ── Notification channels (OCP: add Teams/SMS without touching services) ──
        List<NotificationService> notifications = Arrays.asList(
                new EmailNotificationService(),
                new SlackNotificationService()
        );

        // ── Services ──
        IdGenerator userIdGenerator    = new AtomicIdGenerator(1L);
        IdGenerator projectIdGenerator = new AtomicIdGenerator(1L);
        IdGenerator issueIdGenerator   = new AtomicIdGenerator(1L);

        UserService    userService    = new UserServiceImpl(userRepo, notifications, userIdGenerator);
        ProjectService projectService = new ProjectServiceImpl(projectRepo, userRepo, notifications, projectIdGenerator);
        IssueService   issueService   = new IssueServiceImpl(issueRepo, userRepo, notifications, issueIdGenerator);

        // ── Report service (SRP: reporting is a dedicated component) ──
        ReportService reportService = new ProjectReportService(projectRepo, issueRepo);

        // ── Exporters (OCP: add PDF by implementing IssueExporter, nothing else changes) ──
        List<IssueExporter> exporters = Arrays.asList(
                new JsonIssueExporter(),
                new XmlIssueExporter(),
                new CsvIssueExporter()
        );

        // ═══════════════════════════════════════════════════════════════════════
        banner("DEMO: GOOD SOLUTION (SOLID PRINCIPLES)");

        // ── Create users ──
        section("Creating Users");
        User admin     = userService.createUser("Admin User", "admin@example.com", UserRole.ADMIN);
        User developer = userService.createUser("Dev User",   "dev@example.com",   UserRole.DEVELOPER);

        // ── Create project ──
        section("Creating Project");
        Project project = projectService.createProject("Sample Project", "PROJ", admin.getId());
        projectService.addMember(project.getId(), developer.getId());

        // ── Create issue ──
        section("Creating Issue");
        Issue issue = issueService.createIssue(
                "Fix login bug",
                "Users cannot login with SSO",
                IssueType.BUG,
                project.getId(),
                admin.getId()
        );

        // ── Assign issue ──
        section("Assigning Issue");
        issueService.assignIssue(issue.getId(), developer.getId());

        // ── Change status ──
        section("Changing Status to IN_PROGRESS");
        issueService.changeStatus(issue.getId(), IssueStatus.IN_PROGRESS);

        // ── Add comment ──
        section("Adding Comment");
        issueService.addComment(issue.getId(), "Root cause identified, working on fix.", developer.getId());

        // ── Export ──
        section("Exporting Issue");
        issueService.findById(issue.getId()).ifPresent(i -> {
            for (IssueExporter exporter : exporters) {
                System.out.println(exporter.getFormat() + ": " + exporter.export(i));
            }
        });

        // ── Reports ──
        section("Generating Reports");
        reportService.generateProjectReport(project.getId());
        reportService.generateIssueReport(issue.getId());

        // ── Permission check via LSP-safe UserRole enum ──
        section("Permission Checks (LSP-safe UserRole enum)");
        for (UserRole role : UserRole.values()) {
            System.out.printf("%-20s canEdit=%-5b canDelete=%b%n",
                    role, role.canEditIssue(), role.canDeleteIssue());
        }

        // ── Status transition guard (domain rule in Issue entity) ──
        section("Status Transition Guard (domain rule)");
        Issue freshIssue = issueService.createIssue(
                "Validate email format",
                "Email validation is missing on registration",
                IssueType.TASK,
                project.getId(),
                admin.getId()
        );

        // Try to close directly from OPEN — must be rejected
        System.out.println("\nAttempting OPEN → CLOSED (invalid transition):");
        try {
            issueService.changeStatus(freshIssue.getId(), IssueStatus.CLOSED);
            System.out.println("ERROR: transition should have been blocked!");
        } catch (IllegalStateException e) {
            System.out.println("Correctly blocked: " + e.getMessage());
        }

        // Valid flow: OPEN → IN_PROGRESS → CLOSED
        System.out.println("\nValid flow: OPEN → IN_PROGRESS → CLOSED:");
        issueService.changeStatus(freshIssue.getId(), IssueStatus.IN_PROGRESS);
        issueService.changeStatus(freshIssue.getId(), IssueStatus.CLOSED);
        System.out.println("Issue closed successfully after passing through IN_PROGRESS.");

        // Close the original issue too
        issueService.changeStatus(issue.getId(), IssueStatus.CLOSED);
        System.out.println("Original issue also closed.");

        // ── Summary ──
        banner("SOLID PRINCIPLES APPLIED");
        System.out.println("S — SRP : Issue, User, Project are pure domain objects.");
        System.out.println("          Persistence, notification, export, reporting are separate classes.");
        System.out.println("O — OCP : New exporters / notification channels → implement interface, done.");
        System.out.println("L — LSP : UserRole enum — every value substitutable, permission logic self-contained.");
        System.out.println("I — ISP : IssueService / UserService / ProjectService / ReportService are focused.");
        System.out.println("D — DIP : Services depend on Repository / NotificationService abstractions.");
    }

    private static void banner(String title) {
        String line = "=".repeat(title.length() + 4);
        System.out.println("\n" + line);
        System.out.println("= " + title + " =");
        System.out.println(line + "\n");
    }

    private static void section(String title) {
        System.out.println("\n--- " + title + " ---");
    }
}
