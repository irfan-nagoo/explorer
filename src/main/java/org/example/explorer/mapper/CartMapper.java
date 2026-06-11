package org.example.explorer.mapper;


import lombok.RequiredArgsConstructor;
import org.example.explorer.calculation.ENINDPriceBreakdownStrategy;
import org.example.explorer.calculation.ENUSPriceBreakdownStrategy;
import org.example.explorer.calculation.PriceBreakdownStrategy;
import org.example.explorer.domain.Cart;
import org.example.explorer.object.CartObject;
import org.example.explorer.object.LineItemObject;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CartMapper {

    private final ENINDPriceBreakdownStrategy enindCostBreakdownStrategy;
    private final ENUSPriceBreakdownStrategy enusCostBreakdownStrategy;

    public Cart toCart(CartObject cart) {

        var locale = Locale.getDefault();
        PriceBreakdownStrategy priceBreakdownStrategy = switch (locale.getCountry()) {
            case "US" -> enusCostBreakdownStrategy;
            case "IN" -> enindCostBreakdownStrategy;
            default -> throw new IllegalArgumentException("Unknown locale " + locale);
        };

        return Cart.builder()
                .id(cart.getId())
                .lineItems(cart.getLineItems().stream()
                        .map(LineItemObject::toLineItem)
                        .collect(Collectors.toSet()))
                .priceBreakdownStrategy(priceBreakdownStrategy)
                .build();
    }

}
