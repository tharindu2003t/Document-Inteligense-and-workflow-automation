package com.documind.auth;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** Accept public sign-in and registration requests before a user has a token. */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

    /** Validate the staff details and return only the public account result. */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        // 1. Let the service verify the invitation and role.
        return service.register(request);
    }

    /** Require a department when signing in. */
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        // 1. Return a token only after the service verifies the credentials.
        return service.login(request);
    }
}
