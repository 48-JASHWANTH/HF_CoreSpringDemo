package org.example.notificationService;

import org.example.NotificationService;

public class WhatsappService implements NotificationService {
    @Override
    public void sendMessage() {
        System.out.println("You have been notified using Whatsapp...");
    }
}
