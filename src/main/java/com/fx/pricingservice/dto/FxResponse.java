package com.fx.pricingservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class FxResponse {
    private String base;
    private BigDecimal amount;
    private Map<String, BigDecimal> converted;
}
