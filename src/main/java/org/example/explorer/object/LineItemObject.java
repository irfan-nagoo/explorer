package org.example.explorer.object;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.explorer.domain.LineItem;

@Builder
@AllArgsConstructor
@Getter
public class LineItemObject {

    private final Long id;
    private final ItemObject item;
    private final Integer quantity;


    public LineItem toLineItem() {
        return LineItem.builder()
                .id(id)
                .item(item.toItem())
                .quantity(quantity)
                .build();
    }
}
