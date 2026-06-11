package org.example.explorer.domain;


import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Seller {

    private final Long id;
    private final String name;
    private final Person owner;
    private final String address;
}
