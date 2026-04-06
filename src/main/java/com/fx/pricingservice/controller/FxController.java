package com.fx.pricingservice.controller;

import com.fx.pricingservice.dto.FxResponse;
import com.fx.pricingservice.service.FxConversionService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/fx")
public class FxController {

    private final FxConversionService service;

    public FxController(FxConversionService service) {
        this.service = service;
    }

    @GetMapping("/convert")
    public FxResponse convert(
            @RequestParam String base,
            @RequestParam BigDecimal amount) {

        FxResponse response = new FxResponse();
        response.setBase(base);
        response.setAmount(amount);
        response.setConverted(service.convert(base, amount));

        return response;
    }
}
