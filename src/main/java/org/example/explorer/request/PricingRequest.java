package org.example.explorer.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.explorer.object.CartObject;

@Builder
@AllArgsConstructor
@Getter
public class PricingRequest {

    private final CartObject cart;
}
