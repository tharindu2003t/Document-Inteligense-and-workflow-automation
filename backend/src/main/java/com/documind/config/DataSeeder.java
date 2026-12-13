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
        // 1. Create the six departments and governance scope.
        seed("OPERATIONS", "Operations", "OPS", "Reports");
        seed("FINANCE", "Finance", "FIN", "Supplier Invoices");
        seed("HR", "Human Resources", "HR", "Personnel");
        seed("PROCUREMENT", "Procurement", "PROC", "Purchase Orders");
        seed("LEGAL", "Legal", "LEG", "Contracts");
        seed("CUSTOMER_SERVICE", "Customer Service", "SUP", "Tickets");
        seed("GOVERNANCE", "Governance", "GOV", "Policies");

        // 2. Create only missing staff accounts.
        for (Role role : Role.values()) {
            String email = role.name().toLowerCase(java.util.Locale.ROOT) + "@company.example";
            String id = "TEST-" + role.name();
            if (!users.existsByEmailOrEmpId(email, id)) {
                users.save(new User(null, id, "Demo " + role, email, encoder.encode("123"),
                        role, role.global() ? null : "OPERATIONS", true));
            }
        }
    }

    /** Keep repeated startup safe. */
    private void seed(String code, String name, String prefix, String category) {
        // 1. Reuse an existing department when possible.
        Department dept = departments.findByCode(code).orElseGet(() ->
                departments.save(new Department(null, code, name,
                        code.toLowerCase(java.util.Locale.ROOT) + "@company.example", prefix + "-2026", true)));
        // 2. Restore protection even if an earlier setup was incomplete.
        Category general = categories.findByDepartmentAndNameIgnoreCase(dept, "General")
                .orElseGet(() -> new Category(null, "General", dept, true, true));
        general.setProtectedBucket(true);
        general.setActive(true);
        categories.save(general);
        // 3. Add the normal category only once.
        if (categories.findByDepartmentAndNameIgnoreCase(dept, category).isEmpty()) {
            categories.save(new Category(null, category, dept, false, true));
        }
    }
}
