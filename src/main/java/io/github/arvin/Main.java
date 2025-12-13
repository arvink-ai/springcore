package io.github.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConifg.class);
        var parrot = context.getBean("koko",Parrot.class);
        System.out.println("Application info: " + context.getBean(String.class));
        System.out.println("Application version: " + context.getBean(int.class));
        System.out.println(parrot.getName());
        System.out.println("Number of Parrot beans: " + context.getBeansOfType(Parrot.class).size());
        System.out.println(context.getBean("kuku",Parrot.class).getName());
        System.out.println(context.getBean("miki",Parrot.class).getName());
        System.out.println(context.getBean("koko",Parrot.class).getName());
        System.out.println(context.getBean(Parrot.class).getName());
        System.out.println("Number of Parrot beans: " + context.getBeansOfType(Parrot.class).size());
    }
}