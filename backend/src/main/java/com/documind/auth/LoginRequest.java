package com.documind.auth;

import com.documind.common.Role;
import jakarta.validation.constraints.*;

/** Require credentials and a department for sign-in. */
public record LoginRequest(
        @NotBlank @Email @Size(max = 254) @Pattern(regexp = "(?i)[^@ ]+@company[.]example") String email,
        @NotBlank @Size(max = 72) String password,
        @NotBlank String departmentCode) {}
