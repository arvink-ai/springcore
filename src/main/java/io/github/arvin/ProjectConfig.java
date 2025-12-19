package io.github.arvin;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {
    @Bean
    public Parrot parrot1() {
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean
    public Parrot parrot2() {
        Parrot p = new Parrot();
        p.setName("Miki");
        return p;
    }

    @Bean
    public Person person(@Qualifier("parrot2") Parrot parrot2) {
        var p = new Person();
        p.setName("Siddhartha");
        p.setParrot(parrot2);
        return p;
    }

    @Bean
    public Person person2(@Qualifier("parrot1") Parrot parrot1) {
        var p = new Person();
        p.setName("Pawan");
        p.setParrot(parrot1);
        return p;
    }
}
