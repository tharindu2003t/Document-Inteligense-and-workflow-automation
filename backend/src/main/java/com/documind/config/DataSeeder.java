package com.documind.config;

import com.documind.common.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Profile;

/** Create local demo data so each department can receive documents. */
@Component
@Profile("dev")
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final DepartmentRepository departments;
    private final CategoryRepository categories;
    private final UserRepository users;
    private final PasswordEncoder encoder;

    /** Prepare local data when the server starts. */
    @Transactional
    public void run(String... args) {
        // 1. Only the six mailboxes receive buckets. GOV is a sign-in scope.
        DepartmentCatalog.ALL.forEach(this::seed);

        // 2. Create only missing staff accounts.
        for (Role role : Role.values()) {
            String email = role.name().toLowerCase(java.util.Locale.ROOT) + "@company.example";
            String id = "TEST-" + role.name();
            if (!users.existsByEmailOrEmpId(email, id)) {
                users.save(new User(null, id, "Demo " + role, email, encoder.encode("123"),
                        role, role.global() ? "GOV" : "OPERATIONS", true));
            }
        }
    }

    /** Keep repeated startup safe. */
    private void seed(DepartmentCatalog entry) {
        // 1. Reuse the department and preserve any decision to disable it.
        String code = entry.code();
        Department dept = departments.findByCode(code).orElseGet(Department::new);
        if (dept.getId() == null) dept.setActive(true);
        dept.setCode(code);
        dept.setName(entry.name());
        dept.setMailboxEmail(entry.mailbox());
        dept.setInviteCode(entry.invite());
        departments.save(dept);
        // 2. Restore protection even if an earlier setup was incomplete.
        Category general = categories.findByDepartmentCodeAndNameIgnoreCase(dept.getCode(), "General")
                .orElseGet(() -> new Category(null, "General", dept.getCode(), true, true));
        general.setProtectedBucket(true);
        general.setActive(true);
        categories.save(general);
        // 3. Add each configured category once without deleting staff-created buckets.
        for (var lesson : entry.lessons()) {
            if (categories.findByDepartmentCodeAndNameIgnoreCase(code, lesson.category()).isEmpty()) {
                categories.save(new Category(null, lesson.category(), code, false, true));
            }
        }
    }
}
