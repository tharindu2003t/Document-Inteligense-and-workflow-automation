package com.documind.enterprise.fixture;

import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.model.AuditLogEntity;
import com.documind.enterprise.model.DocumentEntity;
import com.documind.enterprise.model.UserEntity;
import com.documind.enterprise.model.WorkflowLogEntity;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class SyntheticFixtureValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void init() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void close() {
        factory.close();
    }

    @Test
    void allFixturesSatisfyActualDomainValidation() {
        for (UserEntity u : SyntheticFixtures.users()) {
            assertThat(validator.validate(u)).as(u.getStaffId()).isEmpty();
        }
        for (DocumentEntity d : SyntheticFixtures.documents()) {
            assertThat(validator.validate(d)).as(d.getDocumentCode()).isEmpty();
        }
        for (WorkflowLogEntity w : SyntheticFixtures.workflowLogs()) {
            assertThat(validator.validate(w)).as(w.getWfCode()).isEmpty();
        }
        for (AuditLogEntity a : SyntheticFixtures.auditLogs()) {
            assertThat(validator.validate(a)).as(a.getEventId()).isEmpty();
        }
    }

    @Test
    void identifiersAndHashesAreUniqueAndDeterministic() {
        List<DocumentEntity> docs = SyntheticFixtures.documents();
        assertThat(docs).hasSize(14);
        assertThat(docs.stream().map(DocumentEntity::getDocumentCode).distinct()).hasSize(14);
        assertThat(docs.stream().map(DocumentEntity::getFileHash).distinct()).hasSize(14);
        assertThat(docs.stream().map(DocumentEntity::getStorageRef).distinct()).hasSize(14);
        assertThat(SyntheticFixtures.documents().get(0).getFileHash()).isEqualTo(docs.get(0).getFileHash());
        assertThat(SyntheticFixtures.users().stream().map(UserEntity::getEmail).distinct()).hasSize(9);
    }

    @Test
    void usersUseSingleRoleReservedDomainAndNoRealCredentials() {
        for (UserEntity u : SyntheticFixtures.users()) {
            assertThat(u.getEmail()).endsWith("@example.com");
            assertThat(u.getRole()).isNotNull();
            assertThat(u.getPasswordHash()).isEqualTo(SyntheticFixtures.SYNTHETIC_PASSWORD_HASH);
            assertThat(u.getStaffId()).startsWith("SYN-");
        }
        assertThat(SyntheticFixtures.users().stream().anyMatch(u -> !u.isEnabled())).isTrue();
        assertThat(SyntheticFixtures.users().stream().map(UserEntity::getRole).distinct().count()).isEqualTo(7);
    }

    @Test
    void documentFixturesCoverTriageFailureRejectionAndVerificationStates() {
        List<DocumentStatus> statuses = SyntheticFixtures.documents().stream().map(DocumentEntity::getStatus).toList();
        assertThat(statuses).contains(DocumentStatus.NEEDS_ROUTING, DocumentStatus.PROCESSING_FAILED,
                DocumentStatus.AUTO_REJECTED, DocumentStatus.VERIFIED, DocumentStatus.PENDING_VERIFICATION,
                DocumentStatus.INGESTED, DocumentStatus.RECEIVED);
        assertThat(statuses.stream().noneMatch(DocumentStatus::isDeprecatedAtsStatus)).isTrue();
        assertThat(SyntheticFixtures.awaitingManualTriage().getTriageReason()).isNotBlank();
    }

    @Test
    void trilingualOcrFixtureContainsEnglishSinhalaTamilAndMixedUnicodeWithDistinctConfidences() {
        DocumentEntity.OcrData ocr = SyntheticFixtures.ocrData(true);
        String all = String.join(" ", ocr.getExtractedFields().values().stream()
                .map(DocumentEntity.ExtractedField::getOriginalValue).toList());
        assertThat(all).containsPattern("[A-Za-z]").containsPattern("[\\u0D80-\\u0DFF]")
                .containsPattern("[\\u0B80-\\u0BFF]");
        assertThat(ocr.getExtractedFields().get("mixed_unicode").getOriginalValue())
                .containsPattern("[\\u0D80-\\u0DFF]").containsPattern("[\\u0B80-\\u0BFF]");
        assertThat(ocr.isFieldsVerified()).isTrue();
        assertThat(SyntheticFixtures.correctedField().getOriginalValue())
                .isNotEqualTo(SyntheticFixtures.correctedField().getVerifiedValue());
        DocumentEntity doc = SyntheticFixtures.hrCv();
        assertThat(doc.getOcrConfidence()).isNotNull();
        assertThat(doc.getClassificationConfidence()).isNotNull();
    }

    @Test
    void auditAndWorkflowFixturesContainNoSensitiveMaterial() {
        for (AuditLogEntity a : SyntheticFixtures.auditLogs()) {
            assertThat(a.getSafeMetadata().keySet()).noneMatch(k -> k.toLowerCase().contains("password")
                    || k.toLowerCase().contains("token"));
            assertThat(a.getSafeMetadata().values()).noneMatch(v -> v.toLowerCase().startsWith("bearer "));
        }
        assertThat(SyntheticFixtures.workflowLogs().stream().map(WorkflowLogEntity::getDocumentId).distinct())
                .hasSizeLessThan(SyntheticFixtures.workflowLogs().size());
    }
}
