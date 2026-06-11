package org.example.explorer.object;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.example.explorer.domain.Person;

@Builder
@AllArgsConstructor
@Getter
public class PersonObject {

    private final Long id;
    private final String name;
    private final String email;


    public Person toPerson() {

        return Person.builder()
                .id(id)
                .name(name)
                .email(email)
                .build();
    }
}
