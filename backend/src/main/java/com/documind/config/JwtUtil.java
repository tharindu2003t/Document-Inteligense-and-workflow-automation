package com.documind.config;

import com.documind.common.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Sign and verify tokens so clients cannot change their role or department. */
@Component
public class JwtUtil {
    private final SecretKey key;
    private final long lifetime;

    /** Read the shared secret or create a temporary key for local development. */
    public JwtUtil(@Value("${jwt.secret}") String secret,
                   @Value("${jwt.expiration-ms}") long lifetime) {
        // 1. Tokens signed with a temporary key expire when the application restarts.
        key = secret.isBlank() ? Jwts.SIG.HS256.key().build()
                : Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        this.lifetime = lifetime;
    }

    /** Give global staff one consistent department label. */
    public static String scope(User user) {
        // 1. Translate a missing department to the governance scope.
        return user.getRole().global() ? "GOV" : user.getDepartmentCode();
    }

    /** Create a token with the verified account details. */
    public String sign(User user) {
        // 1. Set the issue time and expiration before signing.
        Date now = new Date();
        return Jwts.builder().subject(user.getEmail()).claim("role", user.getRole().name())
                .claim("dept", scope(user)).issuedAt(now)
                .expiration(new Date(now.getTime() + lifetime)).signWith(key).compact();
    }

    /** Read claims only after checking the signature and expiration. */
    public Claims validate(String token) {
        // 1. Reject invalid tokens before creating an authenticated session.
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
