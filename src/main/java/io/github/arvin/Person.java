package io.github.arvin;


import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
class Person {
    private String name;
    private Parrot parrot;
}
