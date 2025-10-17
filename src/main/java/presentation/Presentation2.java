package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao","metier", "config"})
public class Presentation2 {

    public static void main(String[] args) {

        // Activate the "dev" profile
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        // profile
        //context.getEnvironment().setActiveProfiles("dev"); // DaoImpl2
        // production
        context.getEnvironment().setActiveProfiles("prod"); // DaoImpl
        // file
        //context.getEnvironment().setActiveProfiles("file"); // DaoFile
        // api
        //context.getEnvironment().setActiveProfiles("api"); // DaoApi

        context.register(Presentation2.class);
        context.refresh();

        // retrieve the metier bean
        IMetier metier = context.getBean(IMetier.class);

        // execution and display result
        System.out.println("Result: " + metier.calcul());
        context.close();
    }
}
