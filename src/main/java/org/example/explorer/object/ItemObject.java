package org.example.explorer.object;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.explorer.constant.CurrencyType;
import org.example.explorer.domain.Item;
import org.example.explorer.vo.Money;

@Builder
@AllArgsConstructor
@Getter
public class ItemObject {

    private final Long id;
    private final String title;
    private final String description;
    private final SellerObject seller;
    private final Money price;


    public Item toItem() {
        return Item.builder()
                .id(id)
                .title(title)
                .description(description)
                .seller(seller.toSeller())
                .price(price)
                .build();
    }

}
