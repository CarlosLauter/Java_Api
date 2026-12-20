package com.example.api.strategy;

import com.example.api.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Padrão FACTORY: escolhe a Strategy certa pelo tipo informado. */
@Component
public class DiscountStrategyFactory {
    private final Map<String, DiscountStrategy> strategies;

    public DiscountStrategyFactory(List<DiscountStrategy> all) {
        this.strategies = all.stream().collect(Collectors.toMap(DiscountStrategy::type, Function.identity()));
    }

    public DiscountStrategy get(String type) {
        DiscountStrategy strategy = strategies.get(type == null ? "NONE" : type.toUpperCase());
        if (strategy == null) {
            throw new BadRequestException("Tipo de desconto inválido: " + type + ". Use " + strategies.keySet());
        }
        return strategy;
    }
}
