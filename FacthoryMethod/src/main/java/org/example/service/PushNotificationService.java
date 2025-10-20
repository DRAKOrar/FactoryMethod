package org.example.service;

import org.example.domain.Notifier;
import org.example.factory.NotificationService;
import org.example.factory.PushNotifier;

// PushNotificationService.java
public class PushNotificationService extends NotificationService {
    @Override
    protected Notifier createNotifier() {
        return new PushNotifier();
    }
}
