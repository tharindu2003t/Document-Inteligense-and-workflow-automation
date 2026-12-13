package com.documind.auth;

import com.documind.common.*;
import com.documind.config.JwtUtil;
import java.util.Locale;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

/** Check identity and department membership before issuing a token. */
@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository users;
    private final DepartmentRepository departments;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    /** Check a new account before granting access. */
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        // 1. Normalize identifiers before checking them.
        String email = request.email().toLowerCase(Locale.ROOT);
        String id = request.empId().toUpperCase(Locale.ROOT);
        String scope = request.departmentCode();
        // 2. Governance has its own invitation but no mailbox or document buckets.
        if (request.role().global() != "GOV".equals(scope)) {
            throw new ResponseStatusException(BAD_REQUEST, "Role does not match department");
        }
        String invite = request.role().global() ? "GOV-2026" : departments.findByCode(scope)
                .filter(Department::isActive).map(Department::getInviteCode)
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid department"));
        if (!invite.equals(request.inviteCode())) {
            throw new ResponseStatusException(FORBIDDEN, "Invalid invite code");
        }
        // 3. Reject duplicates before hashing the password.
        if (users.existsByEmailOrEmpId(email, id)) {
            throw new ResponseStatusException(CONFLICT, "Email or employee ID already registered");
        }
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(BAD_REQUEST, "Password exceeds 72 bytes");
        }
        // Shared department codes cannot authorize elevated privileges.
        boolean active = request.role() == Role.DEPT_OFFICER;
        User user = users.save(new User(null, id, request.fullName().trim(), email,
                encoder.encode(request.password()), request.role(),
                scope, active));
        return response(user);
    }

    /** Check the selected department at sign-in. */
    public AuthResponse login(LoginRequest request) {
        // 1. Read the credentials and identify the account.
        User user = users.findByEmail(request.email().toLowerCase(Locale.ROOT))
                .filter(u -> request.password().getBytes(StandardCharsets.UTF_8).length <= 72
                        && encoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid credentials"));
        // 2. Reject disabled accounts and incorrect department choices.
        if (!user.isActive() || !JwtUtil.scope(user).equals(request.departmentCode())
                || (!user.getRole().global() && departments.findByCode(request.departmentCode())
                        .filter(Department::isActive).isEmpty())) {
            throw new ResponseStatusException(FORBIDDEN, "Account disabled or department mismatch");
        }
        return response(user);
    }

    /** Build the token response. */
    private AuthResponse response(User user) {
        // 1. Issue tokens only for active accounts.
        return new AuthResponse(user.isActive() ? jwt.sign(user) : null,
                user.getEmail(), user.getRole(), JwtUtil.scope(user));
    }
}
