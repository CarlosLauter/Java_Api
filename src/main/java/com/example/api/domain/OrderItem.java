package com.example.api.domain;

import java.math.BigDecimal;

public record OrderItem(Long productId, int quantity, BigDecimal unitPrice) {
    public BigDecimal lineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
