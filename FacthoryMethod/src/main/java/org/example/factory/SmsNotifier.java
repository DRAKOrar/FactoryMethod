package org.example.factory;

import org.example.domain.Notification;
import org.example.domain.Notifier;

// SmsNotifier.java
public class SmsNotifier implements Notifier {
    @Override
    public void send(Notification notification) {
        // En producción: integración con gateway SMS
        System.out.printf("[SMS] to=%s | msg=%s%n",
                notification.getTo(), notification.getBody());
    }
}
