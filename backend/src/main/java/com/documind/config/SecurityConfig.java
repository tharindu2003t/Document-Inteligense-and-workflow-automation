package com.documind.config;

import com.documind.common.UserRepository;
import java.util.List;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;

/** Choose which requests need a login so we can test intake locally. */
@Configuration
public class SecurityConfig {
    /** Turn method checks off together with URL checks during a private demo. */
    @Configuration
    @EnableMethodSecurity
    @ConditionalOnProperty(name = "documind.security.enabled", matchIfMissing = true, havingValue = "true")
    static class MethodChecks {}

    /** Keep passwords safe even when local API testing is enabled. */
    @Bean
    BCryptPasswordEncoder encoder() {
        // 1. Use the same password format as the seeded users.
        return new BCryptPasswordEncoder();
    }

    /** Set the access rules used before a request reaches a controller. */
    @Bean
    SecurityFilterChain security(HttpSecurity http, JwtUtil jwt, UserRepository users,
                                 @Value("${documind.security.enabled:true}") boolean secured,
                                 @Value("${app.origins}") List<String> origins) throws Exception {
        // 1. Allow the local frontend to call the backend.
        CorsConfiguration cors = new CorsConfiguration();
        cors.setAllowedOrigins(origins);
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        cors.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        // 2. Keep requests stateless so switching JWT checks back on is easy.
        return http.csrf(c -> c.disable())
                .cors(c -> c.configurationSource(request -> cors))
                .headers(h -> h.frameOptions(f -> f.sameOrigin()))
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(a -> {
                    // 3. Swagger and health are public. Other APIs normally need a valid JWT.
                    if (!secured) a.requestMatchers("/api/**").permitAll();
                    a.requestMatchers("/api/auth/**", "/api/health", "/actuator/health", "/swagger-ui/**",
                                "/swagger-ui.html", "/v3/api-docs/**", "/error").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("SUPER_ADMIN")
                        .requestMatchers("/api/documents", "/api/documents/**", "/api/intake/**")
                        .access(new WebExpressionAuthorizationManager("isAuthenticated() and !hasRole('SUPER_ADMIN')"))
                        .anyRequest().authenticated();
                })
                .exceptionHandling(e -> e
                        .authenticationEntryPoint((q, r, ex) -> error(r, 401, "Authentication required"))
                        .accessDeniedHandler((q, r, ex) -> error(r, 403, "Forbidden")))
                .addFilterBefore(new JwtAuthenticationFilter(jwt, users), UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /** Give the frontend a readable error when access is refused. */
    private void error(HttpServletResponse response, int status, String message) throws IOException {
        // 1. Send a JSON error with the matching HTTP status.
        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().printf("{\"status\":%d,\"message\":\"%s\"}", status, message);
    }
}
