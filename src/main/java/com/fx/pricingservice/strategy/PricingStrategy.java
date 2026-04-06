package com.fx.pricingservice.strategy;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal apply(BigDecimal amount);
}
