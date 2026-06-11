package org.example.explorer.calculation;

import org.example.explorer.domain.Cart;
import org.example.explorer.vo.Money;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ENINDTaxCalculationStrategy implements TaxCalculationStrategy {

    private static final double DEFAULT_GST_RATE = 0.18;


    @Override
    public Money calculateTaxes(Cart cart) {
        return cart.getLineItems().stream()
                .map(li -> li.getItem().getPrice().multiple(li.getQuantity()))
                .reduce(Money.DEFAULT_ZERO, Money::add)
                .multiple(BigDecimal.valueOf(DEFAULT_GST_RATE));
    }
}
