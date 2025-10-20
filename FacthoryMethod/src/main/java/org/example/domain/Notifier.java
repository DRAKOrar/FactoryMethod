package org.example.domain;

// Notifier.java
public interface Notifier {
    /**
     * Envía/gestiona la notificación.
     * Implementaciones concretas definen cómo se envía (email, sms, push).
     */
    void send(Notification notification);
}
