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
import com.documind.enterprise.dto.db.DocumentDetailDto;
import com.documind.enterprise.dto.db.DocumentSummaryDto;
import com.documind.enterprise.dto.db.UserSummaryDto;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Comprehensive domain security, boundary, multilingual OCR, approval, workflow, and audit tests.
 */
class DomainSecurityAndBoundaryTest {

    private static final String VALID_SHA256 = "0123456789abcdef".repeat(4);
    private static final String VALID_STORAGE_REF = "2026/12/550e8400-e29b-41d4-a716-446655440000.pdf";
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
    void userPasswordHashIsExcludedFromJsonSerializationToStringAndPublicDto() {
        String syntheticSecret = "$2a$12$SyntheticTestOnlyHashValue999";
        UserEntity user = UserEntity.builder()
                .id("u-1")
                .staffId("EMP-1001")
                .email("finance@example.com")
                .passwordHash(syntheticSecret)
                .fullName("Kamal Silva")
                .department(Department.FINANCE)
                .role(UserRole.DEPT_MANAGER)
                .enabled(true)
                .createdAt(Instant.parse("2026-12-03T10:00:00Z"))
                .updatedAt(Instant.parse("2026-12-03T10:05:00Z"))
                .build();

        String json = new ObjectMapper().writeValueAsString(user);
        assertThat(json).doesNotContain(syntheticSecret);
        assertThat(json).doesNotContain("passwordHash");
        assertThat(user.toString()).doesNotContain(syntheticSecret);
        assertThat(user.toString()).contains("role=DEPT_MANAGER");

        assertThat(UserSummaryDto.class.getRecordComponents())
                .extracting(rc -> rc.getName())
                .contains("role")
                .doesNotContain("passwordHash", "roles");
    }

    @Test
    void newlyReceivedDocumentAllowsNullOcrAndClassificationAndEnforces20MiBBoundaries() throws IOException {
        assertThat(DocumentEntity.MAX_FILE_SIZE_BYTES).isEqualTo(20_971_520L);
        String yml = Files.readString(Path.of("src/main/resources/application.yml"));
        assertThat(yml).contains("max-file-size: 20MB");

        for (long validSize : new long[]{1L, 20_971_519L, 20_971_520L}) {
            DocumentEntity doc = baseValidDocumentBuilder()
                    .fileSizeBytes(validSize)
                    .detectedLanguage(null)
                    .ocrConfidence(null)
                    .classificationConfidence(null)
                    .triageReason(null)
                    .ocrData(null)
                    .approvalState(null)
                    .build();
            assertThat(validator.validate(doc)).isEmpty();
        }

        for (long invalidSize : new long[]{-1L, 0L, 20_971_521L}) {
            DocumentEntity invalidDoc = baseValidDocumentBuilder()
                    .fileSizeBytes(invalidSize)
                    .build();
            Set<ConstraintViolation<DocumentEntity>> violations = validator.validate(invalidDoc);
            assertThat(violations).extracting(v -> v.getPropertyPath().toString())
                    .contains("fileSizeBytes");
        }
    }

    @Test
    void hybridTriageModelsManualRoutingRejectionAndProcessingFailureDistinctly() {
        DocumentEntity manualTriage = baseValidDocumentBuilder()
                .department(Department.UNCLASSIFIED)
                .category(DocumentCategory.UNCLASSIFIED)
                .status(DocumentStatus.NEEDS_ROUTING)
                .ocrConfidence(88.0)
                .classificationConfidence(58.5)
                .triageReason("High OCR quality but uncertain department classification")
                .build();
        assertThat(validator.validate(manualTriage)).isEmpty();

        DocumentEntity processingFailed = baseValidDocumentBuilder()
                .department(Department.UNCLASSIFIED)
                .category(DocumentCategory.UNCLASSIFIED)
                .status(DocumentStatus.PROCESSING_FAILED)
                .triageReason("Tesseract engine timeout")
                .ocrData(DocumentEntity.OcrData.builder()
                        .extractionError("OCR process timed out")
                        .build())
                .build();
        assertThat(validator.validate(processingFailed)).isEmpty();

        DocumentEntity invalidClassification = baseValidDocumentBuilder()
                .classificationConfidence(Double.NaN)
                .build();
        assertThat(validator.validate(invalidClassification)).isNotEmpty();

        DocumentEntity outOfRangeClassification = baseValidDocumentBuilder()
                .classificationConfidence(101.0)
                .build();
        assertThat(validator.validate(outOfRangeClassification)).extracting(v -> v.getPropertyPath().toString())
                .contains("classificationConfidence");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "../etc/passwd",
            "..\\secret.pdf",
            "/etc/passwd",
            "C:\\temp\\doc.pdf",
            "2026/12/not-a-uuid.pdf",
            "2026/13/550e8400-e29b-41d4-a716-446655440000.pdf"
    })
    void unsafeOrNonUuidStorageRefIsRejected(String badStorageRef) {
        DocumentEntity doc = baseValidDocumentBuilder()
                .storageRef(badStorageRef)
                .build();

        Set<ConstraintViolation<DocumentEntity>> violations = validator.validate(doc);
        assertThat(violations).extracting(v -> v.getPropertyPath().toString())
                .contains("storageRef");
    }

    @Test
    void publicDocumentDtosNeverExposeStorageRef() {
        assertThat(DocumentSummaryDto.class.getRecordComponents())
                .extracting(rc -> rc.getName())
                .doesNotContain("storageRef");
        assertThat(DocumentDetailDto.class.getRecordComponents())
                .extracting(rc -> rc.getName())
                .doesNotContain("storageRef");
    }

    @Test
    void trilingualUnicodeOcrAndBoundingBoxBoundsAreValidated() {
        DocumentEntity.ExtractedField sinhalaField = DocumentEntity.ExtractedField.builder()
                .label("අයදුම්කරුගේ නම")
                .originalValue("සුනිල් ජයසිංහ")
                .verifiedValue("සුනිල් ජයසිංහ (සත්‍යාපිත)")
                .confidence(0.0)
                .boundingBox(new OcrBoundingBox(1, 0.1, 0.2, 0.5, 0.3))
                .build();

        DocumentEntity.ExtractedField tamilField = DocumentEntity.ExtractedField.builder()
                .label("விண்ணப்பதாரர் பெயர்")
                .originalValue("சுனில் ஜெயசிங்க")
                .verifiedValue("சுனில் ஜெயசிங்க")
                .confidence(100.0)
                .boundingBox(new OcrBoundingBox(2, 0.0, 0.0, 1.0, 1.0))
                .build();

        DocumentEntity validDoc = baseValidDocumentBuilder()
                .detectedLanguage(SupportedLanguage.TA)
                .ocrConfidence(88.5)
                .ocrData(DocumentEntity.OcrData.builder()
                        .extractedText("English + සිංහල + தமிழ் sample OCR text")
                        .extractedFields(Map.of("siName", sinhalaField, "taName", tamilField))
                        .fieldsVerified(false)
                        .build())
                .build();

        assertThat(validator.validate(validDoc)).isEmpty();

        OcrBoundingBox outOfBoundsBox = new OcrBoundingBox(1, 0.8, 0.2, 0.5, 0.2);
        assertThat(validator.validate(outOfBoundsBox)).isNotEmpty();

        OcrBoundingBox nanBox = new OcrBoundingBox(1, Double.NaN, 0.2, 0.1, 0.2);
        assertThat(validator.validate(nanBox)).isNotEmpty();

        DocumentEntity nanConfidenceDoc = baseValidDocumentBuilder()
                .ocrConfidence(Double.NaN)
                .build();
        assertThat(validator.validate(nanConfidenceDoc)).isNotEmpty();
    }

    @Test
    void approvalStageOutOfBoundsAndNegativeAmountFailValidation() {
        DocumentEntity doc = baseValidDocumentBuilder()
                .approvalState(DocumentEntity.ApprovalState.builder()
                        .tier(ApprovalTier.TIER_2_SINGLE_LEVEL)
                        .totalAmount(new BigDecimal("-10.00"))
                        .stages(List.of("Stage 1", "Stage 2"))
                        .currentStageIndex(2)
                        .decisions(List.of(DocumentEntity.ApprovalStepRecord.builder()
                                .stageName("Stage 1")
                                .decision(ApprovalDecision.APPROVED)
                                .actorId("EMP-1001")
                                .decidedAt(Instant.now())
                                .build()))
                        .build())
                .build();

        Set<ConstraintViolation<DocumentEntity>> violations = validator.validate(doc);
        assertThat(violations).extracting(v -> v.getPropertyPath().toString())
                .contains("approvalState.totalAmount", "approvalState.currentStageIndexWithinBounds");
    }

    @Test
    void workflowTemporalInversionAndAuditSensitiveMetadataAreRejected() {
        WorkflowLogEntity invalidWf = WorkflowLogEntity.builder()
                .wfCode("WF-999")
                .documentId("doc-1")
                .documentCode("DOC-999")
                .documentTitle("Sample.pdf")
                .sourceChannel(IntakeChannel.WEB_PORTAL)
                .fromDepartment(Department.OPERATIONS)
                .toDepartment(Department.FINANCE)
                .summary("Test handoff")
                .status(WorkflowStatus.ACTIVE_HANDOFF)
                .steps(List.of(WorkflowLogEntity.WorkflowStep.builder()
                        .title("Step 1")
                        .description("Created")
                        .state("done")
                        .build()))
                .createdAt(Instant.parse("2026-12-03T12:00:00Z"))
                .updatedAt(Instant.parse("2026-12-03T11:00:00Z"))
                .build();

        assertThat(validator.validate(invalidWf)).isNotEmpty();

        Map<String, String> unsafeMeta = new HashMap<>();
        unsafeMeta.put("jwtToken", "Bearer synthetic-jwt-value");
        AuditLogEntity unsafeAudit = AuditLogEntity.builder()
                .eventId("EVT-999")
                .timestamp(Instant.now())
                .actorId("EMP-1001")
                .action("LOGIN_ATTEMPT")
                .targetEntity("UserEntity")
                .targetId("EMP-1001")
                .outcome(AuditOutcome.FAILURE)
                .safeMetadata(unsafeMeta)
                .build();

        assertThat(validator.validate(unsafeAudit)).isNotEmpty();
        assertThat(unsafeAudit.toString()).doesNotContain("synthetic-jwt-value");
    }

    @Test
    void deprecatedAtsStatusesAreIdentifiedWithoutBreakingEnumCompatibility() {
        assertThat(DocumentStatus.HR_SHORTLISTED.isDeprecatedAtsStatus()).isTrue();
        assertThat(DocumentStatus.ATS_REJECTED.isDeprecatedAtsStatus()).isTrue();
        assertThat(DocumentStatus.RECEIVED.isDeprecatedAtsStatus()).isFalse();
        assertThat(DocumentStatus.APPROVED.isDeprecatedAtsStatus()).isFalse();
    }

    private DocumentEntity.DocumentEntityBuilder baseValidDocumentBuilder() {
        return DocumentEntity.builder()
                .documentCode("DOC-1001")
                .fileHash(VALID_SHA256)
                .originalFilename("sample.pdf")
                .mimeType("application/pdf")
                .fileSizeBytes(2048L)
                .storageRef(VALID_STORAGE_REF)
                .channel(IntakeChannel.WEB_PORTAL)
                .department(Department.FINANCE)
                .category(DocumentCategory.INVOICE)
                .status(DocumentStatus.RECEIVED)
                .uploadedBy("EMP-1001")
                .createdAt(Instant.parse("2026-12-03T10:00:00Z"))
                .updatedAt(Instant.parse("2026-12-03T10:01:00Z"));
    }
}
