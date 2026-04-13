import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"controler", "model"})
public class Labwork21Application {
    public static void main(String[] args) {
        SpringApplication.run(Labwork21Application.class, args);
    }
}