package com.example.api.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsoleNotifier implements Notifier {
    private static final Logger log = LoggerFactory.getLogger(ConsoleNotifier.class);

    @Override
    public void send(String message) {
        log.info("[CONSOLE] {}", message);
    }
}
