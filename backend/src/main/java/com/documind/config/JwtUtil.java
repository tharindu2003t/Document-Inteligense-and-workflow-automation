package com.documind.config;

import com.documind.common.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private final SecretKey key;
    private final long lifetime;

    public JwtUtil(@Value("${jwt.secret}") String secret,
                   @Value("${jwt.expiration-ms}") long lifetime) {
        key = secret.isBlank() ? Jwts.SIG.HS256.key().build()
                : Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        this.lifetime = lifetime;
    }

    public static String scope(User user) {
        return Objects.requireNonNullElse(user.getDepartmentCode(), "GOVERNANCE");
    }

    public String sign(User user) {
        Date now = new Date();
        return Jwts.builder().subject(user.getEmail()).claim("role", user.getRole().name())
                .claim("dept", scope(user)).issuedAt(now)
                .expiration(new Date(now.getTime() + lifetime)).signWith(key).compact();
    }

    public Claims validate(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
