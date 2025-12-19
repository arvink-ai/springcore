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
    public Parrot parrot() {
        var parrot =  new Parrot();
        parrot.setName("KuKu");
        return parrot;
    }
    @Bean
    public Person person() {
        var person = new Person();
        person.setName("Ella");
        return person;
    }


}
