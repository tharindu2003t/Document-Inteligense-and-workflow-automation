package com.documind;

import com.documind.common.*;
import com.documind.config.DataSeeder;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Check that the original login and admin rules still work with strict security. */
@SpringBootTest(properties = "documind.security.enabled=true")
@ActiveProfiles("dev")
@AutoConfigureMockMvc
@Transactional
class StepOneTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Autowired DepartmentRepository departments;
    @Autowired CategoryRepository categories;
    @Autowired UserRepository users;
    @Autowired DataSeeder seeder;

    /** Check the selected department at sign-in. */
    private String login(String name, String dept, int expected) throws Exception {
        // 1. Build the login request from the test inputs.
        String body = """
                {"email":"%s@company.example","password":"123","departmentCode":"%s"}
                """.formatted(name, dept);
        var result = mvc.perform(post("/api/auth/login").contentType("application/json").content(body))
                .andExpect(status().is(expected)).andReturn();
        return "Bearer " + mapper.readTree(result.getResponse().getContentAsString()).path("token").asText();
    }

    /** Verify repeatable setup and API discovery. */
    @Test
    void seedAndDocs() throws Exception {
        // 1. Run setup again and count the saved rows.
        seeder.run();
        assertThat(departments.count()).isEqualTo(6);
        assertThat(categories.count()).isEqualTo(28);
        assertThat(categories.findAll()).filteredOn(Category::isProtectedBucket).hasSize(6);
        // 2. Check the proposal labels independently of the training vocabulary.
        checkDepartment("OPERATIONS", "operations@company.example", "OPS-2026",
                "Sub-contractor Production Reports",
                "Third-Party Quality Test Reports",
                "Delivery Notes & Bills of Lading",
                "Equipment Maintenance Quotations", "General");
        checkDepartment("FINANCE", "finance@company.example", "FIN-2026",
                "Supplier Invoices",
                "Utility Bills",
                "Payment Receipts",
                "Credit / Debit Notes", "General");
        checkDepartment("HR", "hr@company.example", "HR-2026",
                "Job Applications / CVS (ATS Module)",
                "Educational & Skill Certificates",
                "External Training Proposals", "General");
        checkDepartment("PROCUREMENT", "procurement@company.example", "PROC-2026",
                "Supplier Quotations",
                "Proforma Invoices",
                "Supplier Registration Forms",
                "Delivery Schedules", "General");
        checkDepartment("LEGAL", "legal@company.example", "LEG-2026",
                "Commercial Contracts",
                "Legal Notices",
                "Regulatory / Export Compliance Certificates", "General");
        checkDepartment("CUSTOMER_SERVICE", "support@company.example", "SUP-2026",
                "Customer Complaints",
                "Refund / Return Requests",
                "Warranty Claims",
                "Order Modification Requests", "General");
        assertThat(users.count()).isEqualTo(5);
        departments.findAll().forEach(d -> assertThat(categories
                .findByDepartmentCodeAndNameIgnoreCase(d.getCode(), "General").orElseThrow().isProtectedBucket()).isTrue());
    }

    /** MongoDB's health command needs the same transaction-free request as a browser. */
    @Test
    @Transactional(propagation = org.springframework.transaction.annotation.Propagation.NOT_SUPPORTED)
    void publicHealth() throws Exception {
        // 1. Check both public health routes and API discovery without a token.
        mvc.perform(get("/actuator/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
        mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.database").value("mongodb"));
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk()).andExpect(jsonPath("$.paths").exists());
    }

    /** Check registration rules. */
    @Test
    void registration() throws Exception {
        // 1. Prepare a valid officer request.
        String body = """
                {"empId":"E1","email":"one@company.example","fullName":"Test One","password":"longpassword",
                "role":"DEPT_OFFICER","departmentCode":"HR","inviteCode":"HR-2026"}
                """;
        // 2. Exercise invalid and duplicate requests as well as successful registration.
        var url = "/api/auth/register";
        mvc.perform(post(url).contentType("application/json").content(body.replace("HR-2026", "wrong")))
                .andExpect(status().isForbidden());
        mvc.perform(post(url).contentType("application/json").content(body.replace("company.example", "example.org")))
                .andExpect(status().isBadRequest());
        mvc.perform(post(url).contentType("application/json").content(body))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.token").isString());
        mvc.perform(post(url).contentType("application/json").content(body)).andExpect(status().isConflict());
    }

    /** Verify the mailbox, invitation and full list of buckets for one department. */
    private void checkDepartment(String code, String mailbox, String invite, String... names) {
        // 1. Match the mailbox and code exactly.
        Department department = departments.findByCode(code).orElseThrow();
        assertThat(department.getMailboxEmail()).isEqualTo(mailbox);
        assertThat(department.getInviteCode()).isEqualTo(invite);
        // 2. Reject missing, additional or misspelled categories.
        assertThat(categories.findAll()).filteredOn(c -> code.equals(c.getDepartmentCode()))
                .extracting(Category::getName).containsExactlyInAnyOrder(names);
    }

    /** The frontend can sign in as each demo role and register in all seven scopes. */
    @Test
    void scopes() throws Exception {
        // 1. Test all five demo passwords and department choices.
        for (Role role : Role.values()) {
            String scope = role.global() ? "GOV" : "OPERATIONS";
            assertThat(login(role.name().toLowerCase(java.util.Locale.ROOT), scope, 200)).startsWith("Bearer ey");
        }
        // 2. All six departmental invitations and the separate governance invitation must work.
        var invites = java.util.Map.of("OPERATIONS", "OPS-2026", "FINANCE", "FIN-2026", "HR", "HR-2026",
                "LEGAL", "LEG-2026", "CUSTOMER_SERVICE", "SUP-2026", "PROCUREMENT", "PROC-2026", "GOV", "GOV-2026");
        for (var invite : invites.entrySet()) {
            String scope = invite.getKey();
            String role = scope.equals("GOV") ? "INTERNAL_AUDITOR" : "DEPT_OFFICER";
            String body = """
                    {"empId":"ID-%1$s","fullName":"New Staff","email":"new%1$s@company.example",
                     "password":"new-password","role":"%2$s","departmentCode":"%1$s","inviteCode":"%3$s"}
                    """.formatted(scope, role, invite.getValue());
            mvc.perform(post("/api/auth/register").contentType("application/json").content(body))
                    .andExpect(status().isCreated()).andExpect(jsonPath("$.departmentCode").value(scope));
        }
    }

    /** Check account and role restrictions. */
    @Test
    void staffAccess() throws Exception {
        // 1. Try an incorrect department and invalid credentials.
        login("super_admin", "HR", 403);
        login("unknown", "HR", 401);
        String admin = login("super_admin", "GOV", 200);
        String officer = login("dept_officer", "OPERATIONS", 200);
        mvc.perform(get("/api/documents")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/documents").header("Authorization", admin)).andExpect(status().isForbidden());
        mvc.perform(get("/api/documents/paged").header("Authorization", admin)).andExpect(status().isForbidden());
        mvc.perform(get("/api/documents").header("Authorization", officer)).andExpect(status().isOk());
        String staff = "/api/admin/staff";
        mvc.perform(get(staff).header("Authorization", officer)).andExpect(status().isForbidden());
        mvc.perform(get(staff).header("Authorization", admin)).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].passwordHash").doesNotExist());
        // 2. Disable the officer and retry the existing token.
        String id = users.findByEmail("dept_officer@company.example").orElseThrow().getId();
        mvc.perform(patch(staff + "/" + id).header("Authorization", admin)
                .contentType("application/json").content("""
                        {"active":false}
                        """)).andExpect(status().isNoContent());
        mvc.perform(get(staff).header("Authorization", officer)).andExpect(status().isUnauthorized());
        login("dept_officer", "OPERATIONS", 403);
    }

    /** Check the browser request made before a React update. */
    @Test
    void frontendCors() throws Exception {
        // 1. Both development origins must be allowed to send the token.
        for (String origin : java.util.List.of("http://localhost:5173", "http://localhost:3000")) {
            mvc.perform(options("/api/documents/abc/review").header("Origin", origin)
                            .header("Access-Control-Request-Method", "PUT")
                            .header("Access-Control-Request-Headers", "Authorization"))
                    .andExpect(status().isOk())
                    .andExpect(header().string("Access-Control-Allow-Origin", origin))
                    .andExpect(header().string("Access-Control-Allow-Headers", "Authorization"));
        }
    }

    /** Test the mandatory bucket rule. */
    @Test
    void protectGeneral() throws Exception {
        // 1. Sign in as an administrator.
        String admin = login("super_admin", "GOV", 200);
        mvc.perform(post("/api/admin/departments").header("Authorization", admin)
                .contentType("application/json").content("""
                        {"code":"IT","name":"IT","mailboxEmail":"it@company.example","inviteCode":"IT-2026"}
                        """)).andExpect(status().isCreated()).andExpect(jsonPath("$.inviteCode").doesNotExist());
        Department dept = departments.findByCode("IT").orElseThrow();
        String url = "/api/admin/categories/" +
                categories.findByDepartmentCodeAndNameIgnoreCase(dept.getCode(), "General").orElseThrow().getId();
        // 2. Try deleting and disabling the same protected bucket.
        mvc.perform(delete(url).header("Authorization", admin)).andExpect(status().isForbidden());
        mvc.perform(patch(url).header("Authorization", admin).contentType("application/json")
                .content("{\"active\":false}")).andExpect(status().isForbidden());
    }
}
