package com.example.api.web;

import com.example.api.domain.Order;
import com.example.api.domain.OrderItem;
import com.example.api.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody OrderRequest req) {
        List<OrderItem> items = req.items().stream()
                .map(i -> new OrderItem(i.productId(), i.quantity(), null))
                .toList();
        String type = req.discount() == null ? null : req.discount().type();
        var value = req.discount() == null ? null : req.discount().value();
        return service.create(items, type, value);
    }

    @GetMapping
    public List<Order> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) {
        return service.get(id);
    }
}
