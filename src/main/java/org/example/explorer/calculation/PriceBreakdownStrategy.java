package org.example.explorer.calculation;


import org.example.explorer.domain.Cart;
import org.example.explorer.object.PriceBreakdown;

public interface PriceBreakdownStrategy {

    PriceBreakdown calculatePriceBreakdown(Cart cart);
}
