package org.example.factory;

import org.example.domain.Notification;
import org.example.domain.Notifier;

// NotificationService.java (abstract creator)
public abstract class NotificationService {
    /**
     * Factory method — cada subclase devuelve su Notifier concreto.
     */
    protected abstract Notifier createNotifier();

    /**
     * Lógica común: obtiene el Notifier por el factory method y envía.
     * Aquí podemos añadir validaciones, logging, métricas, etc.
     */
    public void sendNotification(Notification notification) {
        Notifier notifier = createNotifier();
        // lógica común antes/depues si se necesita
        notifier.send(notification);
    }
}
