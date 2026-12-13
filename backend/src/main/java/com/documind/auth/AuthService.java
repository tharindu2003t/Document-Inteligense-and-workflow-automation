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

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository users;
    private final DepartmentRepository departments;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().toLowerCase(Locale.ROOT);
        String id = request.empId().toUpperCase(Locale.ROOT);
        Department dept = departments.findByCode(request.departmentCode())
                .filter(Department::isActive)
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid department"));
        if (request.role().global() != dept.getCode().equals("GOVERNANCE")) {
            throw new ResponseStatusException(BAD_REQUEST, "Role does not match department");
        }
        if (!dept.getInviteCode().equals(request.inviteCode())) {
            throw new ResponseStatusException(FORBIDDEN, "Invalid invite code");
        }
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
                request.role().global() ? null : dept.getCode(), active));
        return response(user);
    }

    public AuthResponse login(LoginRequest request) {
        User user = users.findByEmail(request.email().toLowerCase(Locale.ROOT))
                .filter(u -> request.password().getBytes(StandardCharsets.UTF_8).length <= 72
                        && encoder.matches(request.password(), u.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid credentials"));
        if (!user.isActive() || !JwtUtil.scope(user).equals(request.departmentCode())
                || departments.findByCode(request.departmentCode()).filter(Department::isActive).isEmpty()) {
            throw new ResponseStatusException(FORBIDDEN, "Account disabled or department mismatch");
        }
        return response(user);
    }

    private AuthResponse response(User user) {
        return new AuthResponse(user.isActive() ? jwt.sign(user) : null,
                user.getEmail(), user.getRole(), JwtUtil.scope(user));
    }
}
