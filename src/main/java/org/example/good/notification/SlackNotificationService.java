package org.example.good.notification;

public class SlackNotificationService implements NotificationService {

    @Override
    public void notify(String recipient, String subject, String message) {
        System.out.println("[SLACK] Channel: " + recipient + " | " + subject + " — " + message);
    }
}
