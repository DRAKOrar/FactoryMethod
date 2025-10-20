package org.example;

import org.example.domain.Notification;
import org.example.service.EmailNotificationService;
import org.example.factory.NotificationService;
import org.example.service.PushNotificationService;
import org.example.service.SmsNotificationService;

public class Main {
    public static void main(String[] args) {
        Notification notif = new Notification(
                "student@school.edu",
                "Recordatorio de préstamo",
                "Tu libro vence mañana"
        );

        NotificationService emailService = new EmailNotificationService();
        emailService.sendNotification(notif);

        NotificationService smsService = new SmsNotificationService();
        smsService.sendNotification(notif);

        NotificationService pushService = new PushNotificationService();
        pushService.sendNotification(notif);
    }
}