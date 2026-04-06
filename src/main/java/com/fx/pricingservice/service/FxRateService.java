package com.fx.pricingservice.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class FxRateService {

    private static final Map<String, BigDecimal> RATES = new HashMap<>();

    static {
        RATES.put("SGD", new BigDecimal("1.0"));
        RATES.put("INR", new BigDecimal("80.8"));
        RATES.put("USD", new BigDecimal("0.94"));
    }

    public Map<String, BigDecimal> getRates() {
        return RATES;
    }
}