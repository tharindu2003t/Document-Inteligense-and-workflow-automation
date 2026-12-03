package com.documind.enterprise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

/**
 * Entry point for the DocuMind Enterprise backend application.
 * Excludes UserDetailsServiceAutoConfiguration so no default password is generated before Phase 04 JWT.
 */
@SpringBootApplication(exclude = { UserDetailsServiceAutoConfiguration.class })
public class DocuMindApplication {

    public static void main(String[] args) {
        SpringApplication.run(DocuMindApplication.class, args);
    }
}
