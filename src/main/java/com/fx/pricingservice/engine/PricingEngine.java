package com.fx.pricingservice.engine;

import com.fx.pricingservice.strategy.PricingStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PricingEngine {

    private final PricingStrategy strategy;

    public PricingEngine(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    public BigDecimal calculate(BigDecimal amount) {
        return strategy.apply(amount);
    }
}
