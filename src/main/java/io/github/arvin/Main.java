package io.github.arvin;

import io.github.arvin.ch4.Comment;
import io.github.arvin.ch4.CommentService;
import io.github.arvin.ch4.DBCommentRepository;
import io.github.arvin.ch4.EmailCommentNotificationProxy;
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
    }
}