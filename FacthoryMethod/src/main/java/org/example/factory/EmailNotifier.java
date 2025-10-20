package org.example.factory;

import org.example.domain.Notification;
import org.example.domain.Notifier;

// EmailNotifier.java
public class EmailNotifier implements Notifier {
    @Override
    public void send(Notification notification) {
        // Simulación de envío: en un proyecto real aquí iría integración con SMTP o servicio externo
        System.out.printf("[EMAIL] to=%s | subject=%s | body=%s%n",
                notification.getTo(), notification.getSubject(), notification.getBody());
    }
}
