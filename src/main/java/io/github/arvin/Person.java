package io.github.arvin;


import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Getter
@Setter
class Person {
    @Setter
    private String name;

    private Parrot parrot;
}
