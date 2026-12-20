package com.example.api.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class NoDiscount implements DiscountStrategy {
    @Override public String type() { return "NONE"; }

    @Override
    public BigDecimal apply(BigDecimal subtotal, BigDecimal value) {
        return subtotal;
    }
}
