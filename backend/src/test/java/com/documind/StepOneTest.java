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
@SpringBootTest(properties = "documind.open-api=false")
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
        assertThat(departments.count()).isEqualTo(7);
        assertThat(categories.count()).isEqualTo(14);
        assertThat(users.count()).isEqualTo(5);
        departments.findAll().forEach(d -> assertThat(categories
                .findByDepartmentAndNameIgnoreCase(d, "General").orElseThrow().isProtectedBucket()).isTrue());
        // 2. Check that API documentation loads.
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

    /** Check account and role restrictions. */
    @Test
    void staffAccess() throws Exception {
        // 1. Try an incorrect department and invalid credentials.
        login("super_admin", "HR", 403);
        login("unknown", "HR", 401);
        String admin = login("super_admin", "GOVERNANCE", 200);
        String officer = login("dept_officer", "OPERATIONS", 200);
        String staff = "/api/admin/staff";
        mvc.perform(get(staff).header("Authorization", officer)).andExpect(status().isForbidden());
        mvc.perform(get(staff).header("Authorization", admin)).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].passwordHash").doesNotExist());
        // 2. Disable the officer and retry the existing token.
        Long id = users.findByEmail("dept_officer@company.example").orElseThrow().getId();
        mvc.perform(patch(staff + "/" + id).header("Authorization", admin)
                .contentType("application/json").content("""
                        {"active":false}
                        """)).andExpect(status().isNoContent());
        mvc.perform(get(staff).header("Authorization", officer)).andExpect(status().isUnauthorized());
        login("dept_officer", "OPERATIONS", 403);
    }

    /** Test the mandatory bucket rule. */
    @Test
    void protectGeneral() throws Exception {
        // 1. Sign in as an administrator.
        String admin = login("super_admin", "GOVERNANCE", 200);
        mvc.perform(post("/api/admin/departments").header("Authorization", admin)
                .contentType("application/json").content("""
                        {"code":"IT","name":"IT","mailboxEmail":"it@company.example","inviteCode":"IT-2026"}
                        """)).andExpect(status().isCreated()).andExpect(jsonPath("$.inviteCode").doesNotExist());
        Department dept = departments.findByCode("IT").orElseThrow();
        String url = "/api/admin/categories/" +
                categories.findByDepartmentAndNameIgnoreCase(dept, "General").orElseThrow().getId();
        // 2. Try deleting and disabling the same protected bucket.
        mvc.perform(delete(url).header("Authorization", admin)).andExpect(status().isForbidden());
        mvc.perform(patch(url).header("Authorization", admin).contentType("application/json")
                .content("{\"active\":false}")).andExpect(status().isForbidden());
    }
}
