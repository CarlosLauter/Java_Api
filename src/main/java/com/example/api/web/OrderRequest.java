package com.example.api.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(@NotEmpty @Valid List<Item> items, DiscountRequest discount) {

    public record Item(@NotNull Long productId, @Min(1) int quantity) {}

    /** type: NONE | PERCENTAGE | FIXED */
    public record DiscountRequest(String type, BigDecimal value) {}
}
