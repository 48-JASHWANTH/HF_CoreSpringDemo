package org.example.notificationService;

import org.example.NotificationService;

public class EmailService implements NotificationService {
    @Override
    public void sendMessage() {
        System.out.println("You have been notified using Email...");
    }
}
