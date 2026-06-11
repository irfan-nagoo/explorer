package org.example.explorer.object;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@AllArgsConstructor
@Getter
public class CartObject {

    private final Long id;

    private final List<LineItemObject> lineItems;
}
