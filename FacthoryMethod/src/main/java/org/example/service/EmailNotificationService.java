package org.example.service;

import org.example.domain.Notifier;
import org.example.factory.EmailNotifier;
import org.example.factory.NotificationService;

// EmailNotificationService.java
public class EmailNotificationService extends NotificationService {
    @Override
    protected Notifier createNotifier() {
        // Aquí podríamos leer configuración (SMTP, plantillas...) y pasarla al Notifier
        return new EmailNotifier();
    }
}
