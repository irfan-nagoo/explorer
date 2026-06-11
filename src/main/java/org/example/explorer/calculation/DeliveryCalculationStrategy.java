package org.example.explorer.calculation;

import org.example.explorer.domain.Cart;
import org.example.explorer.vo.Money;

public interface DeliveryCalculationStrategy {

    Money calculateDeliveryCharges(Cart cart);
}
