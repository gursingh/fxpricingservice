package com.fx.pricingservice.service;

import com.fx.pricingservice.engine.PricingEngine;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class FxConversionService {

    private final FxRateService fxRateService;
    private final PricingEngine pricingEngine;

    public FxConversionService(FxRateService fxRateService,
                               PricingEngine pricingEngine) {
        this.fxRateService = fxRateService;
        this.pricingEngine = pricingEngine;
    }

    public Map<String, BigDecimal> convert(String base, BigDecimal amount) {

        Map<String, BigDecimal> rates = fxRateService.getRates();
        Map<String, BigDecimal> result = new HashMap<>();

        for (Map.Entry<String, BigDecimal> entry : rates.entrySet()) {

            String currency = entry.getKey();
            BigDecimal rate = entry.getValue();

            BigDecimal converted = amount.multiply(rate);

            BigDecimal finalAmount = pricingEngine.calculate(converted);

            result.put(currency, finalAmount);
        }

        return result;
    }
}