package org.example.explorer.service.impl;


import lombok.RequiredArgsConstructor;
import org.example.explorer.mapper.CartMapper;
import org.example.explorer.object.PriceBreakdown;
import org.example.explorer.request.PricingRequest;
import org.example.explorer.service.PricingService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PricingServiceImpl implements PricingService {

    private final CartMapper cartMapper;


    @Override
    public PriceBreakdown calculatePriceBreakdown(PricingRequest request) {

        var cart = cartMapper.toCart(request.getCart());
        return cart.calculatePriceBreakdown();
    }
}
