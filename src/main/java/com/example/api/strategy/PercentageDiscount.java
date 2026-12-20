package com.example.api.strategy;

import com.example.api.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class PercentageDiscount implements DiscountStrategy {
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    @Override public String type() { return "PERCENTAGE"; }

    @Override
    public BigDecimal apply(BigDecimal subtotal, BigDecimal value) {
        if (value == null || value.signum() < 0 || value.compareTo(HUNDRED) > 0) {
            throw new BadRequestException("Percentual de desconto deve estar entre 0 e 100");
        }
        BigDecimal discount = subtotal.multiply(value).divide(HUNDRED, 2, RoundingMode.HALF_UP);
        return subtotal.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }
}
