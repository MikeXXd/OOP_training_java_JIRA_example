package org.example.good.notification;

public class EmailNotificationService implements NotificationService {

    @Override
    public void notify(String recipient, String subject, String message) {
        System.out.println("[EMAIL] To: " + recipient);
        System.out.println("        Subject: " + subject);
        System.out.println("        Body: " + message);
    }
}
