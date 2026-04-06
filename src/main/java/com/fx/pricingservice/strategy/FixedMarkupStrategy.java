package com.fx.pricingservice.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FixedMarkupStrategy implements PricingStrategy {

    private static final BigDecimal MARKUP = new BigDecimal("0.02");

    @Override
    public BigDecimal apply(BigDecimal amount) {
        BigDecimal result = amount.multiply(BigDecimal.ONE.add(MARKUP));
        return result.setScale(2, RoundingMode.HALF_UP);
    }
}
