package com.documind.config;

import com.documind.common.UserRepository;
import io.jsonwebtoken.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

/** Read the bearer token so Spring can check access before the controller runs. */
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtil jwt;
    private final UserRepository users;

    /** Process each request once and ignore missing credentials on public routes. */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws IOException, ServletException {
        // 1. Look for the token in the standard HTTP header.
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            try {
                Claims claims = jwt.validate(header.substring(7));
                // 2. Recheck the MongoDB account so disabling staff takes effect immediately.
                users.findByEmail(claims.getSubject()).filter(user -> user.isActive()
                        && user.getRole().name().equals(claims.get("role"))
                        && JwtUtil.scope(user).equals(claims.get("dept")))
                        .ifPresent(user -> SecurityContextHolder.getContext().setAuthentication(
                                new UsernamePasswordAuthenticationToken(user.getEmail(), null,
                                        List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole())))));
            } catch (JwtException | IllegalArgumentException invalid) {
                SecurityContextHolder.clearContext();
            }
        }
        // 3. Let the remaining filters apply URL and role rules.
        chain.doFilter(request, response);
    }
}
