package com.example.api.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Simulado: aqui entraria o envio real de e-mail. */
public class EmailNotifier implements Notifier {
    private static final Logger log = LoggerFactory.getLogger(EmailNotifier.class);

    @Override
    public void send(String message) {
        log.info("[EMAIL simulado] {}", message);
    }
}
