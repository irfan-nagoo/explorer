package org.example.explorer.constant;

import lombok.Getter;

@Getter
public enum CurrencyType {

    INR("₹"),
    USD("$");


    private final String symbol;

    CurrencyType(final String symbol) {
        this.symbol = symbol;
    }
}
