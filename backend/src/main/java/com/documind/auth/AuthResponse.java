package com.documind.auth;

import com.documind.common.Role;
import jakarta.validation.constraints.*;

public record AuthResponse(
        String token, String email, Role role, String departmentCode) {}
