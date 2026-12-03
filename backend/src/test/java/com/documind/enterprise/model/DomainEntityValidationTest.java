package com.documind.enterprise.model;

import com.documind.enterprise.domain.ApprovalDecision;
import com.documind.enterprise.domain.ApprovalTier;
import com.documind.enterprise.domain.AuditOutcome;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentCategory;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.domain.UserRole;
import com.documind.enterprise.domain.WorkflowStatus;
import com.documind.enterprise.dto.common.OcrBoundingBox;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class DomainEntityValidationTest {

    private static final String VALID_SHA256 = "a".repeat(64);
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidator() {
        validatorFactory.close();
    }

    @Test
    void validUserEntityPassesValidation() {
        UserEntity user = UserEntity.builder()
                .staffId("EMP-1001")
                .email("finance@example.com")
                .passwordHash("$2a$12$examplehashvalue")
                .fullName("Kamal Silva")
                .department(Department.FINANCE)
                .roles(Set.of(UserRole.DEPT_MANAGER))
                .enabled(true)
                .createdAt(Instant.now())
                .build();

        assertThat(validator.validate(user)).isEmpty();
    }

    @Test
    void invalidEmailAndEmptyRolesFailUserValidation() {
        UserEntity user = UserEntity.builder()
                .staffId("EMP-1002")
                .email("not-an-email")
                .passwordHash("$2a$12$examplehashvalue")
                .fullName("Test User")
                .department(Department.HR)
                .roles(Set.of())
                .build();

        Set<ConstraintViolation<UserEntity>> violations = validator.validate(user);
        assertThat(violations).extracting(v -> v.getPropertyPath().toString())
                .contains("email", "roles");
    }

    @Test
    void validDocumentEntityWithCvAndOcrVerificationFieldsPassesValidation() {
        DocumentEntity.ExtractedField applicantField = DocumentEntity.ExtractedField.builder()
                .label("Applicant name")
                .originalValue("Sunil Jayasinghe")
                .verifiedValue("Sunil Jayasinghe (Verified)")
                .confidence(95.0)
                .boundingBox(new OcrBoundingBox(1, 0.10, 0.20, 0.35, 0.05))
                .build();

        DocumentEntity doc = DocumentEntity.builder()
                .documentCode("DOC-4103")
                .fileHash(VALID_SHA256)
                .originalFilename("cv_sample.pdf")
                .mimeType("application/pdf")
                .fileSizeBytes(102400L)
                .storageRef("2026/12/550e8400-e29b-41d4-a716-446655440000.pdf")
                .channel(IntakeChannel.WEB_PORTAL)
                .department(Department.HR)
                .category(DocumentCategory.CV_JOB_APPLICATION)
                .status(DocumentStatus.RECEIVED)
                .detectedLanguage(SupportedLanguage.SI)
                .ocrConfidence(95.0)
                .uploadedBy("EMP-1001")
                .ocrData(DocumentEntity.OcrData.builder()
                        .extractedText("Sample CV text")
                        .extractedFields(Map.of("applicantName", applicantField))
                        .fieldsVerified(true)
                        .verifiedBy("EMP-1001")
                        .verifiedAt(Instant.now())
                        .build())
                .approvalState(DocumentEntity.ApprovalState.builder()
                        .tier(ApprovalTier.TIER_2_SINGLE_LEVEL)
                        .totalAmount(new BigDecimal("45000.00"))
                        .stages(List.of("OCR Extracted", "HR Received"))
                        .currentStageIndex(1)
                        .decisions(List.of(DocumentEntity.ApprovalStepRecord.builder()
                                .stageName("HR Received")
                                .decision(ApprovalDecision.APPROVED)
                                .actorId("EMP-1001")
                                .decidedAt(Instant.now())
                                .build()))
                        .build())
                .build();

        assertThat(validator.validate(doc)).isEmpty();
    }

    @Test
    void invalidFileHashAndOutOfRangeConfidenceFailDocumentValidation() {
        DocumentEntity doc = DocumentEntity.builder()
                .documentCode("DOC-BAD")
                .fileHash("short-not-sha256")
                .originalFilename("bad.pdf")
                .mimeType("application/pdf")
                .fileSizeBytes(0L)
                .storageRef("2026/12/uuid-bad.pdf")
                .channel(IntakeChannel.WEB_PORTAL)
                .department(Department.FINANCE)
                .category(DocumentCategory.INVOICE)
                .status(DocumentStatus.INGESTED)
                .ocrConfidence(105.0)
                .uploadedBy("EMP-1001")
                .build();

        Set<ConstraintViolation<DocumentEntity>> violations = validator.validate(doc);
        assertThat(violations).extracting(v -> v.getPropertyPath().toString())
                .contains("fileHash", "fileSizeBytes", "ocrConfidence");
    }

    @Test
    void validWorkflowLogAndAuditLogPassValidation() {
        WorkflowLogEntity wf = WorkflowLogEntity.builder()
                .wfCode("WF-904")
                .documentId("doc-id-1")
                .documentCode("DOC-2041")
                .documentTitle("Apex_Invoice.pdf")
                .language(SupportedLanguage.EN)
                .sourceChannel(IntakeChannel.IMAP_EMAIL)
                .fromDepartment(Department.OPERATIONS)
                .toDepartment(Department.FINANCE)
                .summary("Operations verified -> Finance Board")
                .status(WorkflowStatus.ACTIVE_HANDOFF)
                .steps(List.of(WorkflowLogEntity.WorkflowStep.builder()
                        .title("1. Email Intake")
                        .description("Received via IMAP")
                        .state("done")
                        .completedAt(Instant.now())
                        .build()))
                .build();

        AuditLogEntity audit = AuditLogEntity.builder()
                .eventId("EVT-1001")
                .timestamp(Instant.now())
                .actorId("EMP-1001")
                .actorRole(UserRole.DEPT_MANAGER)
                .department(Department.FINANCE)
                .action("DOCUMENT_VERIFIED")
                .targetEntity("DocumentEntity")
                .targetId("DOC-2041")
                .outcome(AuditOutcome.SUCCESS)
                .requestId("req-123")
                .safeMetadata(Map.of("channel", "WEB_PORTAL"))
                .build();

        assertThat(validator.validate(wf)).isEmpty();
        assertThat(validator.validate(audit)).isEmpty();
    }
}
