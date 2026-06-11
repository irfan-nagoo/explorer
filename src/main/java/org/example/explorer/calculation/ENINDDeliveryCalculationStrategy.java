package org.example.explorer.calculation;

import org.example.explorer.domain.Cart;
import org.example.explorer.vo.Money;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ENINDDeliveryCalculationStrategy implements DeliveryCalculationStrategy {

    private static final int DEFAULT_PURCHASE_THRESHOLD = 500;
    private static final int DEFAULT_DELIVERY_CHARGES = 50;

    @Override
    public Money calculateDeliveryCharges(Cart cart) {

        var totalPrice = cart.getLineItems().stream()
                .map(li -> li.getItem().getPrice().multiple(li.getQuantity()))
                .reduce(Money.DEFAULT_ZERO, Money::add);
        return totalPrice.isGreaterThan(BigDecimal.valueOf(DEFAULT_PURCHASE_THRESHOLD)) ?
                Money.DEFAULT_ZERO
                : Money.valueOf(BigDecimal.valueOf(DEFAULT_DELIVERY_CHARGES));
    }
}
