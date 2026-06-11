package org.example.explorer.calculation;

import lombok.RequiredArgsConstructor;
import org.example.explorer.domain.Cart;
import org.example.explorer.object.BasicPriceBreakdown;
import org.example.explorer.object.PriceBreakdown;
import org.example.explorer.vo.Money;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ENINDPriceBreakdownStrategy implements PriceBreakdownStrategy {

    private final ENINDTaxCalculationStrategy taxCalculationStrategy;
    private final ENINDDeliveryCalculationStrategy deliveryCalculationStrategy;


    @Override
    public PriceBreakdown calculatePriceBreakdown(Cart cart) {

        var baseTotalCost = cart.getLineItems().stream()
                .map(li -> li.getItem().getPrice().multiple(li.getQuantity()))
                .reduce(Money.DEFAULT_ZERO, Money::add);
        var totalTaxes = taxCalculationStrategy.calculateTaxes(cart);
        var totalDeliveryCharges = deliveryCalculationStrategy.calculateDeliveryCharges(cart);
        var totalCost = baseTotalCost.add(totalTaxes).add(totalDeliveryCharges);

        return BasicPriceBreakdown.builder()
                .baseTotalCost(baseTotalCost)
                .taxes(totalTaxes)
                .deliveryCharges(totalDeliveryCharges)
                .totalCost(totalCost)
                .build();
    }
}
