package org.example.explorer.domain;


import lombok.Builder;
import lombok.Getter;
import org.example.explorer.calculation.PriceBreakdownStrategy;
import org.example.explorer.object.PriceBreakdown;

import java.util.Set;

@Builder
@Getter
public class Cart {

    private final Long id;
    private final Set<LineItem> lineItems;

    private final PriceBreakdownStrategy priceBreakdownStrategy;

    public PriceBreakdown calculatePriceBreakdown() {
        return priceBreakdownStrategy.calculatePriceBreakdown(this);
    }
}
