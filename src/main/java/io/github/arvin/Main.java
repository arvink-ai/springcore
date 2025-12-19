package io.github.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConifg.class);
        var parrot = context.getBean(Parrot.class);
        System.out.println(context.getBean(Parrot.class).getName());
        System.out.println("Number of Parrot beans: " + context.getBeansOfType(Parrot.class).size());
        var person = context.getBean(Person.class);
        var p = person.getParrot();
        System.out.println("person parrot is " + (p  == null ? "null"  : p.getName()));
        System.out.println(context.getBean(Person.class).getName());
        System.out.println("Number of Person beans: " + context.getBeansOfType(Person.class).size());
        var bird = new Parrot();
        bird.setName("Mimi");
        System.out.println("Number of Parrot beans: " + context.getBeansOfType(Parrot.class).size());
    }
}