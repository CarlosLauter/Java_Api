package com.example.api.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record Order(Long id, List<OrderItem> items, BigDecimal subtotal,
                    String discountType, BigDecimal total, Instant createdAt) {

    public Order withId(Long newId) {
        return new Order(newId, items, subtotal, discountType, total, createdAt);
    }

    /** Padrão BUILDER: monta o pedido passo a passo. */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private List<OrderItem> items = List.of();
        private BigDecimal subtotal = BigDecimal.ZERO;
        private String discountType = "NONE";
        private BigDecimal total = BigDecimal.ZERO;
        private Instant createdAt = Instant.now();

        public Builder items(List<OrderItem> items) { this.items = items; return this; }
        public Builder subtotal(BigDecimal subtotal) { this.subtotal = subtotal; return this; }
        public Builder discountType(String discountType) { this.discountType = discountType; return this; }
        public Builder total(BigDecimal total) { this.total = total; return this; }
        public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }

        public Order build() {
            return new Order(null, items, subtotal, discountType, total, createdAt);
        }
    }
}
