package org.example.explorer.domain;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class LineItem {

    private final Long id;
    private final Item item;
    private final Integer quantity;
}
