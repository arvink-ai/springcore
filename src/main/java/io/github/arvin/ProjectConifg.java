package io.github.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.beans.BeanProperty;

@Configuration
@ComponentScan(basePackages = "io.github.arvin")
public class ProjectConifg {

    @Bean
    public Person person(Parrot parrot1) {
        var person = new Person();
        person.setName("Ella");
        person.setParrot(parrot1);
        return person;
    }

    @Bean
    public Parrot parrot() {
        var parrot =  new Parrot();
        parrot.setName("KuKu");
        return parrot;
    }
}
