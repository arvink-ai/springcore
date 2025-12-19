package io.github.arvin;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Getter
@Setter
public class Parrot {
    @Setter
    private String name;
    private Person person;
}
