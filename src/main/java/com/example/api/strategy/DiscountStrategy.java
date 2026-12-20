package com.example.api.strategy;

import java.math.BigDecimal;

/** Padrão STRATEGY: cada tipo de desconto é um algoritmo intercambiável. */
public interface DiscountStrategy {
    String type();
    BigDecimal apply(BigDecimal subtotal, BigDecimal value);
}
