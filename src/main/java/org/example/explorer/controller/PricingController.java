package org.example.explorer.controller;


import lombok.RequiredArgsConstructor;
import org.example.explorer.object.CartObject;
import org.example.explorer.object.PriceBreakdown;
import org.example.explorer.request.PricingRequest;
import org.example.explorer.service.PricingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingController {

    private final PricingService pricingService;

    @PostMapping("/calculate")
    public PriceBreakdown calculatePriceBreakdown(@RequestBody PricingRequest pricingRequest) {
        return pricingService.calculatePriceBreakdown(pricingRequest);
    }

}
