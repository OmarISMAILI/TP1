package net.ismaili.pres;

import net.ismaili.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PresSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("net.ismaili.dao", "net.ismaili.metier");

        IMetier metier = applicationContext.getBean(IMetier.class);

        System.out.println("res= " + metier.calcul());
    }
}
