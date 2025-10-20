package org.example.service;

import org.example.domain.Notifier;
import org.example.factory.NotificationService;
import org.example.factory.SmsNotifier;

// SmsNotificationService.java
public class SmsNotificationService extends NotificationService {
    @Override
    protected Notifier createNotifier() {
        return new SmsNotifier();
    }
}
