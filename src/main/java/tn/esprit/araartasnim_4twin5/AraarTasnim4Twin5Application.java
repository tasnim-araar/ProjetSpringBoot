package tn.esprit.araartasnim_4twin5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
@EnableAspectJAutoProxy
public class AraarTasnim4Twin5Application {

    public static void main(String[] args) {
        SpringApplication.run(AraarTasnim4Twin5Application.class, args);
    }

}
