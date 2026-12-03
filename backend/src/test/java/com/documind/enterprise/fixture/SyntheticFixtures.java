package com.documind.enterprise.fixture;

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
import com.documind.enterprise.model.AuditLogEntity;
import com.documind.enterprise.model.DocumentEntity;
import com.documind.enterprise.model.UserEntity;
import com.documind.enterprise.model.WorkflowLogEntity;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Deterministic, fully synthetic test fixtures (T-003B). No real people, credentials or documents.
 * Not production seed data and never loaded at application startup.
 *
 * <p>File hashes are the SHA-256 of the synthetic text {@code "synthetic-content:" + documentCode},
 * so they are reproducible but do not correspond to any real file.
 */
public final class SyntheticFixtures {

    /** Fixed base instant so every fixture is deterministic. */
    public static final Instant BASE = Instant.parse("2026-01-15T09:00:00Z");

    /** Placeholder value, not a real bcrypt hash and not usable for login. */
    public static final String SYNTHETIC_PASSWORD_HASH = "SYNTHETIC-NOT-A-REAL-HASH-0000";

    private SyntheticFixtures() {
    }

    // ---------------------------------------------------------------- users

    public static UserEntity user(String staffId, Department department, UserRole role, boolean enabled) {
        return UserEntity.builder()
                .id("usr-" + staffId.toLowerCase())
                .staffId(staffId)
                .email(staffId.toLowerCase() + "@example.com")
                .passwordHash(SYNTHETIC_PASSWORD_HASH)
                .fullName("Synthetic User " + staffId)
                .department(department)
                .role(role)
                .enabled(enabled)
                .createdAt(BASE)
                .updatedAt(BASE.plusSeconds(60))
                .build();
    }

    public static List<UserEntity> users() {
        return List.of(
                user("SYN-HR-001", Department.HR, UserRole.DEPT_OFFICER, true),
                user("SYN-HR-002", Department.HR, UserRole.DEPT_REVIEWER, true),
                user("SYN-FIN-001", Department.FINANCE, UserRole.DEPT_APPROVER, true),
                user("SYN-FIN-002", Department.FINANCE, UserRole.FINANCE_HEAD, true),
                user("SYN-PRC-001", Department.PROCUREMENT, UserRole.DEPT_MANAGER, true),
                user("SYN-LEG-001", Department.LEGAL, UserRole.DEPT_REVIEWER, false),
                user("SYN-OPS-001", Department.OPERATIONS, UserRole.DEPT_OFFICER, true),
                user("SYN-IT-001", Department.IT, UserRole.SYSTEM_ADMIN, true),
                user("SYN-DIR-001", Department.ALL, UserRole.DIRECTOR, true));
    }

    // ------------------------------------------------------------ documents

    public static String syntheticSha256(String documentCode) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(("synthetic-content:" + documentCode).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Controlled storage reference in the required YYYY/MM/uuid.ext form; derived from the code hash. */
    public static String storageRef(int n) {
        return String.format("2026/01/%08x-0000-4000-8000-%012x.pdf", n, n);
    }

    public static DocumentEntity.OcrData ocrData(boolean verified) {
        Map<String, DocumentEntity.ExtractedField> fields = new LinkedHashMap<>();
        fields.put("english_text", field("Invoice Total", "Total 1,250.00", "Total 1,250.00", 96.5, 1, 0.10, 0.20));
        fields.put("sinhala_text", field("ගෙවිය යුතු මුදල", "ගෙවිය යුතු මුදල රු. 1,250.00",
                "ගෙවිය යුතු මුදල රු. 1,250.00", 88.0, 1, 0.10, 0.30));
        fields.put("tamil_text", field("செலுத்த வேண்டிய தொகை", "செலுத்த வேண்டிய தொகை ரூ. 1,250.00",
                "செலுத்த வேண்டிய தொகை ரூ. 1,250.00", 85.5, 2, 0.15, 0.25));
        fields.put("mixed_unicode", field("Mixed", "Ref REF-0001 / යොමුව / குறிப்பு",
                verified ? "Ref REF-0001 / යොමුව / குறிப்பு" : null, 79.0, 2, 0.05, 0.50));
        return DocumentEntity.OcrData.builder()
                .extractedText("Synthetic OCR text. සිංහල පෙළ. தமிழ் உரை.")
                .extractedFields(fields)
                .fieldsVerified(verified)
                .verifiedBy(verified ? "SYN-HR-002" : null)
                .verifiedAt(verified ? BASE.plusSeconds(600) : null)
                .build();
    }

    public static DocumentEntity.ExtractedField correctedField() {
        return DocumentEntity.ExtractedField.builder()
                .label("Corrected Amount")
                .originalValue("Total 1,2S0.00")
                .verifiedValue("Total 1,250.00")
                .confidence(62.0)
                .boundingBox(new OcrBoundingBox(1, 0.1, 0.1, 0.3, 0.05))
                .build();
    }

    private static DocumentEntity.ExtractedField field(String label, String original, String verified,
                                                       double confidence, int page, double x, double y) {
        return DocumentEntity.ExtractedField.builder()
                .label(label)
                .originalValue(original)
                .verifiedValue(verified)
                .confidence(confidence)
                .boundingBox(new OcrBoundingBox(page, x, y, 0.4, 0.05))
                .build();
    }

    public static DocumentEntity document(int n, String code, Department department, DocumentCategory category,
                                          DocumentStatus status, SupportedLanguage language) {
        return DocumentEntity.builder()
                .id("doc-" + code.toLowerCase())
                .documentCode(code)
                .fileHash(syntheticSha256(code))
                .originalFilename("synthetic-" + code.toLowerCase() + ".pdf")
                .mimeType("application/pdf")
                .fileSizeBytes(1_024L * n)
                .storageRef(storageRef(n))
                .channel(IntakeChannel.WEB_PORTAL)
                .department(department)
                .category(category)
                .status(status)
                .detectedLanguage(language)
                .ocrConfidence(90.0)
                .classificationConfidence(85.0)
                .displaySummary("Synthetic fixture " + code)
                .uploadedBy("SYN-HR-001")
                .createdAt(BASE.plusSeconds(n * 3600L))
                .updatedAt(BASE.plusSeconds(n * 3600L + 30))
                .build();
    }

    public static DocumentEntity hrCv() {
        DocumentEntity d = document(1, "DOC-SYN-0001", Department.HR, DocumentCategory.CV_JOB_APPLICATION,
                DocumentStatus.VERIFIED, SupportedLanguage.EN);
        d.setOcrData(ocrData(true));
        return d;
    }

    public static DocumentEntity jobApplication() {
        return document(2, "DOC-SYN-0002", Department.HR, DocumentCategory.CV_JOB_APPLICATION,
                DocumentStatus.PENDING_VERIFICATION, SupportedLanguage.SI);
    }

    public static DocumentEntity financeInvoice() {
        DocumentEntity d = document(3, "DOC-SYN-0003", Department.FINANCE, DocumentCategory.INVOICE,
                DocumentStatus.PENDING_APPROVAL, SupportedLanguage.EN);
        d.setApprovalState(DocumentEntity.ApprovalState.builder()
                .tier(ApprovalTier.TIER_2_SINGLE_LEVEL)
                .totalAmount(new BigDecimal("1250.00"))
                .stages(List.of("Dept Approver"))
                .currentStageIndex(0)
                .decisions(List.of(DocumentEntity.ApprovalStepRecord.builder()
                        .stageName("Dept Approver").decision(ApprovalDecision.PENDING)
                        .actorId("SYN-FIN-001").build()))
                .build());
        return d;
    }

    public static DocumentEntity procurementPurchaseOrder() {
        return document(4, "DOC-SYN-0004", Department.PROCUREMENT, DocumentCategory.PURCHASE_ORDER,
                DocumentStatus.APPROVED, SupportedLanguage.TA);
    }

    public static DocumentEntity legalAgreement() {
        return document(5, "DOC-SYN-0005", Department.LEGAL, DocumentCategory.LEGAL_CONTRACT,
                DocumentStatus.IN_REVIEW, SupportedLanguage.EN);
    }

    public static DocumentEntity operationsDocument() {
        return document(6, "DOC-SYN-0006", Department.OPERATIONS, DocumentCategory.WAYBILL,
                DocumentStatus.RECEIVED, SupportedLanguage.EN);
    }

    public static DocumentEntity itServiceDocument() {
        return document(7, "DOC-SYN-0007", Department.IT, DocumentCategory.SERVICE_RENEWAL,
                DocumentStatus.EXTRACTED, SupportedLanguage.EN);
    }

    public static DocumentEntity newlyReceived() {
        DocumentEntity d = document(8, "DOC-SYN-0008", Department.UNCLASSIFIED, DocumentCategory.UNCLASSIFIED,
                DocumentStatus.INGESTED, null);
        d.setOcrConfidence(null);
        d.setClassificationConfidence(null);
        return d;
    }

    public static DocumentEntity awaitingOcr() {
        DocumentEntity d = document(9, "DOC-SYN-0009", Department.UNCLASSIFIED, DocumentCategory.UNCLASSIFIED,
                DocumentStatus.RECEIVED, null);
        d.setOcrConfidence(null);
        d.setClassificationConfidence(null);
        return d;
    }

    public static DocumentEntity awaitingVerification() {
        DocumentEntity d = document(10, "DOC-SYN-0010", Department.FINANCE, DocumentCategory.RECEIPT,
                DocumentStatus.PENDING_VERIFICATION, SupportedLanguage.SI);
        d.setOcrData(ocrData(false));
        return d;
    }

    public static DocumentEntity awaitingManualTriage() {
        DocumentEntity d = document(11, "DOC-SYN-0011", Department.UNCLASSIFIED, DocumentCategory.GENERAL_DOCUMENT,
                DocumentStatus.NEEDS_ROUTING, SupportedLanguage.TA);
        d.setClassificationConfidence(41.0);
        d.setTriageReason("Synthetic: classification uncertain; manual routing required");
        return d;
    }

    public static DocumentEntity processingFailed() {
        DocumentEntity d = document(12, "DOC-SYN-0012", Department.UNCLASSIFIED, DocumentCategory.UNCLASSIFIED,
                DocumentStatus.PROCESSING_FAILED, null);
        d.setOcrConfidence(null);
        d.setClassificationConfidence(null);
        d.setOcrData(DocumentEntity.OcrData.builder().extractionError("Synthetic OCR engine failure").build());
        return d;
    }

    public static DocumentEntity rejected() {
        DocumentEntity d = document(13, "DOC-SYN-0013", Department.UNCLASSIFIED, DocumentCategory.UNCLASSIFIED,
                DocumentStatus.AUTO_REJECTED, SupportedLanguage.EN);
        d.setTriageReason("Synthetic: rejected by gatekeeper fixture");
        return d;
    }

    public static DocumentEntity verifiedDocument() {
        DocumentEntity d = document(14, "DOC-SYN-0014", Department.FINANCE, DocumentCategory.INVOICE,
                DocumentStatus.VERIFIED, SupportedLanguage.EN);
        d.setOcrData(ocrData(true));
        return d;
    }

    public static List<DocumentEntity> documents() {
        return List.of(hrCv(), jobApplication(), financeInvoice(), procurementPurchaseOrder(), legalAgreement(),
                operationsDocument(), itServiceDocument(), newlyReceived(), awaitingOcr(), awaitingVerification(),
                awaitingManualTriage(), processingFailed(), rejected(), verifiedDocument());
    }

    // ------------------------------------------------------------- workflow

    public static WorkflowLogEntity workflowLog(String code, String documentCode, Department from, Department to,
                                                WorkflowStatus status, int n) {
        return WorkflowLogEntity.builder()
                .id("wf-" + code.toLowerCase())
                .wfCode(code)
                .documentId("doc-" + documentCode.toLowerCase())
                .documentCode(documentCode)
                .documentTitle("Synthetic document " + documentCode)
                .language(SupportedLanguage.EN)
                .sourceChannel(IntakeChannel.WEB_PORTAL)
                .fromDepartment(from)
                .toDepartment(to)
                .summary("Synthetic handoff " + code)
                .status(status)
                .steps(List.of(
                        WorkflowLogEntity.WorkflowStep.builder().title("Received").description("Synthetic step 1")
                                .state("DONE").completedAt(BASE.plusSeconds(n * 100L)).build(),
                        WorkflowLogEntity.WorkflowStep.builder().title("Handoff").description("Synthetic step 2")
                                .state(status == WorkflowStatus.COMPLETED ? "DONE" : "ACTIVE").build()))
                .createdAt(BASE.plusSeconds(n * 100L))
                .updatedAt(BASE.plusSeconds(n * 100L + 10))
                .build();
    }

    public static List<WorkflowLogEntity> workflowLogs() {
        return List.of(
                workflowLog("WF-SYN-0001", "DOC-SYN-0003", Department.FINANCE, Department.PROCUREMENT,
                        WorkflowStatus.ACTIVE_HANDOFF, 1),
                workflowLog("WF-SYN-0002", "DOC-SYN-0003", Department.PROCUREMENT, Department.FINANCE,
                        WorkflowStatus.COMPLETED, 2),
                workflowLog("WF-SYN-0003", "DOC-SYN-0005", Department.LEGAL, Department.FINANCE,
                        WorkflowStatus.CANCELLED, 3));
    }

    // ---------------------------------------------------------------- audit

    public static AuditLogEntity auditLog(String eventId, String actorId, String action, String targetEntity,
                                          String targetId, AuditOutcome outcome, int n) {
        return AuditLogEntity.builder()
                .id("aud-" + eventId.toLowerCase())
                .eventId(eventId)
                .timestamp(BASE.plusSeconds(n * 60L))
                .actorId(actorId)
                .actorRole(UserRole.DEPT_OFFICER)
                .department(Department.HR)
                .action(action)
                .targetEntity(targetEntity)
                .targetId(targetId)
                .outcome(outcome)
                .requestId("req-syn-" + n)
                .safeMetadata(Map.of("channel", "WEB_PORTAL", "note", "synthetic"))
                .build();
    }

    public static List<AuditLogEntity> auditLogs() {
        return List.of(
                auditLog("EVT-SYN-0001", "SYN-HR-001", "DOCUMENT_UPLOAD", "DOCUMENT", "DOC-SYN-0001",
                        AuditOutcome.SUCCESS, 1),
                auditLog("EVT-SYN-0002", "SYN-HR-002", "DOCUMENT_VERIFY", "DOCUMENT", "DOC-SYN-0001",
                        AuditOutcome.SUCCESS, 2),
                auditLog("EVT-SYN-0003", "SYN-FIN-001", "DOCUMENT_APPROVE", "DOCUMENT", "DOC-SYN-0003",
                        AuditOutcome.DENIED, 3),
                auditLog("EVT-SYN-0004", "SYN-IT-001", "USER_DISABLE", "USER", "SYN-LEG-001",
                        AuditOutcome.FAILURE, 4));
    }
}
