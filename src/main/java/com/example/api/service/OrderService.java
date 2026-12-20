package com.example.api.service;

import com.example.api.domain.Order;
import com.example.api.domain.OrderItem;
import com.example.api.domain.Product;
import com.example.api.event.OrderCreatedEvent;
import com.example.api.exception.NotFoundException;
import com.example.api.repository.GenericRepository;
import com.example.api.strategy.DiscountStrategyFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
    private final GenericRepository<Order, Long> orderRepository;
    private final ProductService productService;
    private final DiscountStrategyFactory discountFactory;
    private final ApplicationEventPublisher publisher;

    public OrderService(GenericRepository<Order, Long> orderRepository,
                        ProductService productService,
                        DiscountStrategyFactory discountFactory,
                        ApplicationEventPublisher publisher) {
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.discountFactory = discountFactory;
        this.publisher = publisher;
    }

    public Order create(List<OrderItem> requested, String discountType, BigDecimal discountValue) {
        List<OrderItem> items = requested.stream().map(i -> {
            Product p = productService.get(i.productId());
            return new OrderItem(p.id(), i.quantity(), p.price());
        }).toList();

        BigDecimal subtotal = items.stream()
                .map(OrderItem::lineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        String type = discountType == null ? "NONE" : discountType.toUpperCase();
        BigDecimal total = discountFactory.get(type).apply(subtotal, discountValue);

        Order saved = orderRepository.save(Order.builder()
                .items(items)
                .subtotal(subtotal)
                .discountType(type)
                .total(total)
                .build());

        publisher.publishEvent(new OrderCreatedEvent(saved));
        return saved;
    }

    public List<Order> list() {
        return orderRepository.findAll();
    }

    public Order get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido " + id + " não encontrado"));
    }
}
