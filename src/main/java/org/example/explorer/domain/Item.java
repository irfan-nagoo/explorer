package org.example.explorer.domain;

import lombok.Builder;
import lombok.Getter;
import org.example.explorer.constant.CurrencyType;
import org.example.explorer.vo.Money;

@Builder
@Getter
public class Item {

    private final Long id;
    private final String title;
    private final String description;
    private final Seller seller;
    private final Money price;
    private final CurrencyType currency;
}
