package com.example.api.event;

import com.example.api.notification.NotifierFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Padrão OBSERVER: reage ao evento sem o OrderService saber que ele existe. */
@Component
public class OrderNotificationListener {
    private final NotifierFactory notifierFactory;

    public OrderNotificationListener(NotifierFactory notifierFactory) {
        this.notifierFactory = notifierFactory;
    }

    @EventListener
    public void on(OrderCreatedEvent event) {
        notifierFactory.create().send(
                "Pedido #" + event.order().id() + " criado. Total: " + event.order().total());
    }
}
