package co.edu.uniquindio.reto_api_rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(
    exclude = {
        SecurityAutoConfiguration.class
    }
)
public class RetoApiRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetoApiRestApplication.class, args);
    }

}
