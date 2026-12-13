package com.documind.auth;

import com.documind.common.Role;
import jakarta.validation.constraints.*;

/** Validate new staff details before creating an account. */
public record RegisterRequest(
        @NotBlank @Pattern(regexp = "[A-Za-z0-9_-]{1,50}") String empId,
        @NotBlank @Size(max = 150) String fullName,
        @NotBlank @Email @Size(max = 254) @Pattern(regexp = "(?i)[^@ ]+@company[.]example") String email,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotNull Role role,
        @NotBlank String departmentCode,
        @NotBlank String inviteCode) {}
