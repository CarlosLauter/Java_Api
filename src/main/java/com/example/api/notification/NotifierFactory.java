package com.example.api.notification;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Padrão FACTORY METHOD: cria o Notifier conforme o canal configurado. */
@Component
public class NotifierFactory {
    private final String channel;

    public NotifierFactory(@Value("${app.notification.channel:console}") String channel) {
        this.channel = channel;
    }

    public Notifier create() {
        return switch (channel.toLowerCase()) {
            case "email" -> new EmailNotifier();
            default -> new ConsoleNotifier();
        };
    }
}
