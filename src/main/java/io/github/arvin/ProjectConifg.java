package io.github.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.beans.BeanProperty;

@Configuration
public class ProjectConifg {
    @Bean(name="koko")
    Parrot parrot(){
        Parrot parrot = new Parrot();
        parrot.setName("KoKo");
        return parrot;
    }

    @Bean(name="kuku")
    Parrot parrot1(){
        Parrot parrot = new Parrot();
        parrot.setName("KuKu");
        return parrot;
    }

    @Bean(name= "miki")
    Parrot parrot2(){
        Parrot parrot = new Parrot();
        parrot.setName("MiKi");
        return parrot;
    }
    @Bean
    @Primary
    Parrot parrot3(){
        Parrot parrot = new Parrot();
        parrot.setName("hihi");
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
