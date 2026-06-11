package org.example.explorer.object;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.explorer.domain.Seller;

@Builder
@AllArgsConstructor
@Getter
public class SellerObject {

    private final Long id;
    private final String name;
    private final PersonObject owner;
    private final String address;

    public Seller toSeller() {
        return Seller.builder()
                .id(id)
                .name(name)
                .owner(owner.toPerson())
                .address(address)
                .build();
    }
}
