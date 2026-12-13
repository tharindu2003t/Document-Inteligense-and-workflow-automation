package com.documind;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Check that one API action updates every screen that depends on it. */
@SpringBootTest(properties = "documind.security.enabled=true")
@AutoConfigureMockMvc
@ActiveProfiles("dev")
@org.springframework.security.test.context.support.WithMockUser(roles = "DEPT_OFFICER")
@Transactional
class StepThreeTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    /** Keep the two identifiers used by the review and history routes. */
    record Upload(String id, String tracking) {}

    /** Use the public intake route so the tests include real classification. */
    private Upload upload(String department, String filename, String text) throws Exception {
        // 1. Submit a small file to the selected department.
        var file = new MockMultipartFile("file", filename, "text/plain", text.getBytes(StandardCharsets.UTF_8));
        var result = mvc.perform(multipart("/api/intake/upload").file(file).param("departmentCode", department)
                .param("senderEmail", "sender@company.example").param("subject", "Example"))
                .andExpect(status().isCreated()).andReturn();
        // 2. Read the generated references instead of assuming a fixed sequence.
        var doc = mapper.readTree(result.getResponse().getContentAsString());
        return new Upload(doc.get("id").asText(), doc.get("trackingId").asText());
    }

    /** A valid upload must appear in both the timeline and the sender's outbox. */
    @Test
    void intake() throws Exception {
        // 1. Check the audit filters with two different departments.
        var doc = upload("FINANCE", "invoice.txt", "Supplier invoice total");
        upload("HR", "cv.txt", "Employee resume");
        mvc.perform(get("/api/audit").param("departmentCode", "FINANCE").param("trackingId", doc.tracking()))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].action").value("DOCUMENT_INGESTED"));
        mvc.perform(get("/api/audit").param("departmentCode", "HR").param("trackingId", doc.tracking()))
                .andExpect(jsonPath("$.length()").value(0));
        // 2. Local SMTP is off, so the acknowledgment must stay queued.
        mvc.perform(get("/api/notifications/outbox").param("departmentCode", "FINANCE"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].trackingId").value(doc.tracking()))
                .andExpect(jsonPath("$[0].recipientEmail").value("sender@company.example"))
                .andExpect(jsonPath("$[0].stage").value("STAGE_1_INTAKE_ACK"))
                .andExpect(jsonPath("$[0].deliveryStatus").value("QUEUED"));
    }

    /** Both decisions must preserve the original intake event and add a new message. */
    @ParameterizedTest
    @ValueSource(strings = {"APPROVED", "REJECTED"})
    void review(String decision) throws Exception {
        // 1. Move a document out of General while making a decision.
        var doc = upload("FINANCE", "sample.txt", "Rainy day");
        mvc.perform(patch("/api/documents/{id}/review", doc.id()).contentType("application/json").content("""
                {"status":"%s","remarks":"Checked","categoryName":"Supplier Invoices"}
                """.formatted(decision))).andExpect(status().isOk());
        mvc.perform(get("/api/documents/{id}", doc.id())).andExpect(jsonPath("$.status").value(decision));
        // 2. Verify both changes appear in reverse order.
        mvc.perform(get("/api/audit").param("trackingId", doc.tracking()))
                .andExpect(jsonPath("$[0].action").value("DOCUMENT_" + decision))
                .andExpect(jsonPath("$[1].action").value("CATEGORY_REASSIGNED"))
                .andExpect(jsonPath("$[2].action").value("DOCUMENT_INGESTED"));
        // 3. Check that exactly one decision email was added.
        mvc.perform(get("/api/notifications/outbox")).andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].stage").value("STAGE_2_VERIFICATION_DECISION"))
                .andExpect(jsonPath("$[0].trackingId").value(doc.tracking()))
                .andExpect(jsonPath("$[0].body").value(org.hamcrest.Matchers.containsString(decision)));
    }

    /** Check both filters, sorting and the audit history after deletion. */
    @Test
    void pagingAndDeletion() throws Exception {
        // 1. Only the two uncertain Finance files should match this query.
        var first = upload("FINANCE", "a.txt", "Rain");
        var second = upload("FINANCE", "b.txt", "Snow");
        upload("FINANCE", "c.txt", "Supplier invoice total");
        upload("HR", "d.txt", "Sun");
        mvc.perform(get("/api/documents/paged").param("size", "1").param("page", "1")
                        .param("sort", "originalFileName,asc").param("departmentCode", "FINANCE")
                        .param("sign", "AMBER"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.content[0].id").value(second.id()))
                .andExpect(jsonPath("$.content[0].storagePath").doesNotExist());

        // 2. Delete a pending file and confirm its history remains.
        mvc.perform(delete("/api/documents/{id}", first.id())).andExpect(status().isNoContent());
        mvc.perform(get("/api/audit").param("trackingId", first.tracking()))
                .andExpect(jsonPath("$[0].action").value("DOCUMENT_DELETED"));
        mvc.perform(get("/api/documents/{id}", first.id())).andExpect(status().isNotFound());

        // 3. Approval prevents deletion.
        mvc.perform(patch("/api/documents/{id}/review", second.id()).contentType("application/json").content("""
                {"status":"APPROVED","remarks":"Verified"}
                """)).andExpect(status().isOk());
        mvc.perform(delete("/api/documents/{id}", second.id())).andExpect(status().isConflict());
        mvc.perform(get("/api/documents/{id}", second.id())).andExpect(jsonPath("$.status").value("APPROVED"));
    }

    /** A no-reply approval stays visible in the outbox without scheduling delivery. */
    @Test
    void automatedMailbox() throws Exception {
        // 1. Upload an HR application from an automated sender.
        var file = new MockMultipartFile("file", "cv.txt", "text/plain",
                "Job Applications / CVS (ATS Module)".getBytes(StandardCharsets.UTF_8));
        var result = mvc.perform(multipart("/api/intake/upload").file(file).param("departmentCode", "HR")
                        .param("senderEmail", "No-Reply@company.example").param("subject", "Application"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.categoryName").value("Job Applications / CVS (ATS Module)"))
                .andReturn();
        // 2. Only the approval email should be suppressed.
        String id = mapper.readTree(result.getResponse().getContentAsString()).get("id").asText();
        mvc.perform(patch("/api/documents/{id}/review", id).contentType("application/json").content("""
                {"status":"APPROVED","remarks":"Checked"}
                """)).andExpect(status().isOk());
        mvc.perform(get("/api/notifications/outbox").param("departmentCode", "HR"))
                .andExpect(jsonPath("$[0].deliveryStatus").value("SUPPRESSED_NO_REPLY"))
                .andExpect(jsonPath("$[1].deliveryStatus").value("QUEUED"));
    }

    /** Compare the global summary with a department view and verify quarantine rules. */
    @Test
    void dashboard() throws Exception {
        // 1. Submit one document of each colour.
        upload("FINANCE", "invoice.txt", "Supplier invoice total");
        upload("HR", "garden.txt", "Flowers in spring");
        var blocked = upload("FINANCE", "program.exe", "Blocked");
        // 2. Check every counter against those three records.
        mvc.perform(get("/api/dashboard/summary")).andExpect(status().isOk())
                .andExpect(jsonPath("$.totalDocuments").value(3)).andExpect(jsonPath("$.greenCount").value(1))
                .andExpect(jsonPath("$.amberCount").value(1)).andExpect(jsonPath("$.redCount").value(1))
                .andExpect(jsonPath("$.pendingCount").value(2)).andExpect(jsonPath("$.approvedCount").value(0))
                .andExpect(jsonPath("$.rejectedCount").value(0)).andExpect(jsonPath("$.quarantinedCount").value(1))
                .andExpect(jsonPath("$.departmentBreakdown.FINANCE").value(2));
        mvc.perform(get("/api/dashboard/summary").param("departmentCode", "HR"))
                .andExpect(jsonPath("$.totalDocuments").value(1)).andExpect(jsonPath("$.amberCount").value(1))
                .andExpect(jsonPath("$.departmentBreakdown.FINANCE").doesNotExist());
        // 3. Blocked files have history but no acknowledgment.
        mvc.perform(get("/api/audit").param("trackingId", blocked.tracking()))
                .andExpect(jsonPath("$[0].action").value("DOCUMENT_QUARANTINED"));
        mvc.perform(get("/api/notifications/outbox")).andExpect(jsonPath("$.length()").value(2));
    }

    /** Confirm that a candidate is linked to the vacancy and receives a stage update. */
    @Test
    void candidate() throws Exception {
        // 1. Open a job and submit one candidate.
        var job = mvc.perform(post("/api/hr/vacancies").contentType("application/json").content("""
                {"vacancyCode":"DEV1","title":"Developer","departmentCode":"HR","requiredSkills":"Java,SQL"}
                """)).andExpect(status().isCreated()).andReturn();
        String id = mapper.readTree(job.getResponse().getContentAsString()).get("id").asText();
        mvc.perform(post("/api/hr/candidates").contentType("application/json").content("""
                {"vacancyId":"%s","candidateName":"Sam","candidateEmail":"sam@company.example","matchScore":81}
                """.formatted(id))).andExpect(status().isCreated()).andExpect(jsonPath("$.stage").value("APPLIED"));
        // 2. Check the vacancy filter and the candidate notification.
        mvc.perform(get("/api/hr/candidates").param("vacancyId", id))
                .andExpect(jsonPath("$[0].vacancyId").value(id));
        mvc.perform(get("/api/notifications/outbox").param("departmentCode","HR"))
                .andExpect(jsonPath("$[0].recipientEmail").value("sam@company.example"))
                .andExpect(jsonPath("$[0].stage").value("STAGE_3_HR_CANDIDATE_UPDATE"));
    }
}
