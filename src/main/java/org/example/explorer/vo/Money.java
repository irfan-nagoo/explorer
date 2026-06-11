package org.example.explorer.vo;

import lombok.Getter;
import org.example.explorer.constant.CurrencyType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;

@Getter
public class Money {

    public static final Money DEFAULT_ZERO = Money.valueOf(BigDecimal.ZERO);

    private final BigDecimal amount;
    private final CurrencyType currency;

    public Money(BigDecimal amount, CurrencyType currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public static Money valueOf(BigDecimal amount) {
        return valueOf(amount, CurrencyType.valueOf(defaultCurrencyCode()));
    }

    public static Money valueOf(BigDecimal amount, CurrencyType currencyType) {
        return new Money(amount, currencyType);
    }

    public Money add(Money addend) {
        return new Money(this.getAmount().add(addend.getAmount()), this.getCurrency());
    }

    public Money subtract(Money subtract) {
        return new Money(this.getAmount().subtract(subtract.getAmount()), this.getCurrency());
    }

    public Money multiple(Integer quantity) {
        return new Money(this.getAmount().multiply(BigDecimal.valueOf(quantity)), this.getCurrency());
    }

    public Money multiple(BigDecimal quantity) {
        return new Money(this.getAmount().multiply(quantity), this.getCurrency());
    }

    public boolean isGreaterThan(BigDecimal compareTo) {
        return this.amount.compareTo(compareTo) > 0;
    }

    public String toString() {
        return this.currency.getSymbol() +
                this.amount.setScale(2, RoundingMode.HALF_UP);
    }

    private static String defaultCurrencyCode() {
        return NumberFormat.getCurrencyInstance().getCurrency().getCurrencyCode();
    }
}
