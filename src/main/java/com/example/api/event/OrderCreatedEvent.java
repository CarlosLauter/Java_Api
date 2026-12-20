package com.example.api.event;

import com.example.api.domain.Order;

public record OrderCreatedEvent(Order order) {}
