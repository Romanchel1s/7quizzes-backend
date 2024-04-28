package it.sevenbits.sixthpractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * Main application class for starting the Spring Boot application.
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class Application {
    /**
     * Main method to launch the Spring Boot application.
     *
     * @param args The command line arguments passed to the application.
     */
    public static void main(final String[] args) {
        SpringApplication.run(Application.class, args);
    }

}   
