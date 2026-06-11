package org.example.explorer.domain;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Person {

    private final Long id;
    private final String name;
    private final String email;
}
