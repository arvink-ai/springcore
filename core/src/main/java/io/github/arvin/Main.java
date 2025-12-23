package io.github.arvin;

import io.github.arvin.ch4.*;
import io.github.arvin.chTwoAndThree.Parrot;
import io.github.arvin.chTwoAndThree.Person;
import io.github.arvin.chTwoAndThree.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var context =
                new AnnotationConfigApplicationContext(
                        ProjectConfig.class);
        var comment = new Comment();
        comment.setAuthor("Laurentiu");
        comment.setText("Demo comment");
        var commentService = context.getBean(CommentService.class);
        commentService.publishComment(comment);
        var commentService2 = context.getBean(CommentService.class);
        System.out.println(commentService == commentService2);
        var commentRepo = context.getBean("commentPushNotificationProxy", CommentNotificationProxy.class);
        var commentRepo2 = context.getBean("emailCommentNotificationProxy", CommentNotificationProxy.class);
        System.out.println(commentService == commentRepo2);
        System.out.println("Bean count: " + context.getBeanDefinitionCount());
        var names = context.getBeanDefinitionNames();
        for (String beanName : names) {
            System.out.println("Bean name: " + beanName);
        }
    }
}