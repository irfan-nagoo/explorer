package org.example.explorer.calculation;

import org.example.explorer.domain.Cart;
import org.example.explorer.vo.Money;

public interface TaxCalculationStrategy {


    Money calculateTaxes(Cart cart);
}
