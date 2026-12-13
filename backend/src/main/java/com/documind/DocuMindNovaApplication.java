package com.documind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

/** Start Spring Boot so it can find the API and database services. */
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class DocuMindNovaApplication {
    /** Start the application. */
    public static void main(String[] args) {
        // 1. Ask Spring to load the configuration and start the server.
        SpringApplication.run(DocuMindNovaApplication.class, args);
    }
}
