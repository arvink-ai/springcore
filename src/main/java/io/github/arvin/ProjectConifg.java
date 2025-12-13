package io.github.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.beans.BeanProperty;

@Configuration
public class ProjectConifg {
    @Bean
    Parrot parrot(){
        Parrot parrot = new Parrot();
        parrot.setName("KoKo");
        return parrot;
    }

    @Bean
    Parrot parrot1(){
        Parrot parrot = new Parrot();
        parrot.setName("KuKu");
        return parrot;
    }
    @Bean
    Parrot parrot2(){
        Parrot parrot = new Parrot();
        parrot.setName("MiKi");
        return parrot;
    }
    @Bean
    String appName(){
        return "Spring Framework learning exercises";
    }

    @Bean
    int getVersion(){
        return 10;
    }
}
