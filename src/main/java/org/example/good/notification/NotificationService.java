package org.example.good.notification;

/**
 * ISP: single-method contract — callers only need to know how to send a notification.
 * DIP: services depend on this interface, not on Email or Slack classes directly.
 * OCP: add a new channel (Teams, SMS) by implementing this interface — no existing code changes.
 */
public interface NotificationService {

    void notify(String recipient, String subject, String message);
}
