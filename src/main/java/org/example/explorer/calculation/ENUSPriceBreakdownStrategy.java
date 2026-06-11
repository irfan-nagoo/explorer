package org.example.explorer.calculation;

import lombok.RequiredArgsConstructor;
import org.example.explorer.domain.Cart;
import org.example.explorer.object.PriceBreakdown;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ENUSPriceBreakdownStrategy implements PriceBreakdownStrategy {

    @Override
    public PriceBreakdown calculatePriceBreakdown(Cart cart) {
        return null;
    }
}
