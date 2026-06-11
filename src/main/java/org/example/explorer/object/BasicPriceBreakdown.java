package org.example.explorer.object;


import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.example.explorer.vo.Money;

@SuperBuilder
@Getter
public class BasicPriceBreakdown extends PriceBreakdown {

    private final Money baseTotalCost;
    private final Money taxes;
    private final Money deliveryCharges;
    private final Money totalCost;
}
