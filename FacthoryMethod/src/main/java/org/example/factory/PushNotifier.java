package org.example.factory;

import org.example.domain.Notification;
import org.example.domain.Notifier;

// PushNotifier.java
public class PushNotifier implements Notifier {
    @Override
    public void send(Notification notification) {
        // Simulación de notificación push
        System.out.printf("[PUSH] to=%s | title=%s | body=%s%n",
                notification.getTo(), notification.getSubject(), notification.getBody());
    }
}
