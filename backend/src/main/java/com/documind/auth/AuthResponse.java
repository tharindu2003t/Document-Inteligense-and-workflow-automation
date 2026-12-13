package com.documind.auth;

import com.documind.common.Role;
import jakarta.validation.constraints.*;

/** Return the login result without exposing password hashes. */
public record AuthResponse(
        String token, String email, Role role, String departmentCode) {}
