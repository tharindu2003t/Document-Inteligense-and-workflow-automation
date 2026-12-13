package com.documind.auth;

import com.documind.common.Role;
import jakarta.validation.constraints.*;

public record LoginRequest(
        @NotBlank @Email @Size(max = 254) @Pattern(regexp = "(?i)[^@ ]+@company[.]example") String email,
        @NotBlank @Size(max = 72) String password,
        @NotBlank String departmentCode) {}
