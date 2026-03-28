package org.example.bad;

public class DemoBad {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: ŠPATNÉ ŘEŠENÍ (SOLID VIOLATIONS)");
        System.out.println("========================================\n");

        IssueManager manager = new IssueManager();

        User admin = manager.createUser("Admin User", "admin@example.com", "ADMIN");
        User developer = manager.createUser("Dev User", "dev@example.com", "DEVELOPER");

        Project project = manager.createProject("Sample Project", "PROJ", admin.getId());
        manager.addUserToProject(project.getId(), developer.getId());

        System.out.println("\n--- Creating Issue ---");
        Issue issue = manager.createIssue(
            "Fix login bug",
            "Users cannot login",
            "BUG",
            project.getId(),
            admin.getId()
        );

        System.out.println("\n--- Assigning Issue ---");
        issue.assignTo(developer.getId());

        System.out.println("\n--- Changing Status ---");
        issue.changeStatus("IN_PROGRESS");

        System.out.println("\n--- Adding Comment ---");
        issue.addComment("Working on this", developer.getId());

        System.out.println("\n--- Exporting Issue ---");
        System.out.println("JSON: " + issue.exportToJson());
        System.out.println("XML: " + issue.exportToXml());
        System.out.println("CSV: " + issue.exportToCsv());

        System.out.println("\n--- Generating Reports ---");
        issue.generateReport();
        manager.generateProjectReport(project.getId());

        System.out.println("\n--- Demonstrating SOLID Violations ---");
        System.out.println("1. SRP Violation: Issue class má příliš mnoho odpovědností");
        System.out.println("   - Business logika, persistence, notifikace, export, reporting");
        System.out.println("2. OCP Violation: Přidání nového export formátu vyžaduje úpravu Issue");
        System.out.println("3. LSP Violation: User role logika není správně strukturovaná");
        System.out.println("4. ISP Violation: Všechny metody v jedné třídě");
        System.out.println("5. DIP Violation: Přímá závislost na konkrétních implementacích");
    }
}
