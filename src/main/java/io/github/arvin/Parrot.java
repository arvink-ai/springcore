package io.github.arvin;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
@Getter
public class Parrot {
    @Setter
    private String name;
    private Person person;
    @Autowired
    public Parrot(Person person) {
        this.person = person;
    }
}
