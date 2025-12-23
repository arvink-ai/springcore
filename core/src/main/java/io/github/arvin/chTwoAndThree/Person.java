package io.github.arvin.chTwoAndThree;


import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class Person {
    @Setter
    private String name;

    private Parrot parrot;
    @Autowired
    public Person(@Qualifier("parrot2") Parrot parrot2) {
        this.parrot = parrot2;
    }
}
