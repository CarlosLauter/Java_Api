package com.example.api.strategy;

import com.example.api.exception.BadRequestException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DiscountStrategyTest {

    @Test
    void percentageAppliesDiscount() {
        BigDecimal total = new PercentageDiscount().apply(new BigDecimal("200.00"), new BigDecimal("10"));
        assertEquals(new BigDecimal("180.00"), total);
    }

    @Test
    void fixedNeverGoesBelowZero() {
        BigDecimal total = new FixedDiscount().apply(new BigDecimal("50.00"), new BigDecimal("80"));
        assertEquals(0, total.compareTo(BigDecimal.ZERO));
    }

    @Test
    void factoryRejectsUnknownType() {
        var factory = new DiscountStrategyFactory(List.of(new NoDiscount()));
        assertThrows(BadRequestException.class, () -> factory.get("XYZ"));
    }
}
