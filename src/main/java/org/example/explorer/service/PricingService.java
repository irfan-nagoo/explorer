package org.example.explorer.service;


import org.example.explorer.object.PriceBreakdown;
import org.example.explorer.request.PricingRequest;

public interface PricingService {

    PriceBreakdown calculatePriceBreakdown(PricingRequest request);
}
