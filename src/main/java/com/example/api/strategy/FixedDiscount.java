package com.example.api.strategy;

import com.example.api.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FixedDiscount implements DiscountStrategy {
    @Override public String type() { return "FIXED"; }

    @Override
    public BigDecimal apply(BigDecimal subtotal, BigDecimal value) {
        if (value == null || value.signum() < 0) {
            throw new BadRequestException("Valor de desconto não pode ser negativo");
        }
        return subtotal.subtract(value).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }
}
