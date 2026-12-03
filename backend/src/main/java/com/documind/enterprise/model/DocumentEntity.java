package com.documind.enterprise.model;

import com.documind.enterprise.domain.ApprovalDecision;
import com.documind.enterprise.domain.ApprovalTier;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentCategory;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.dto.common.OcrBoundingBox;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Persistent document entity mapped to the "documents" MongoDB collection.
 * Stores metadata, SHA-256 fingerprint, controlled local storage reference,
 * bounded OCR extraction/verification state, and sequential approval state.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "documents")
@CompoundIndex(name = "idx_docs_dept_status_created", def = "{'department': 1, 'status': 1, 'createdAt': -1}")
public class DocumentEntity {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)
    private String documentCode;

    @NotBlank
    @Pattern(regexp = "^[a-f0-9]{64}$", message = "fileHash must be a 64-character lowercase SHA-256 hex digest")
    @Indexed(unique = true)
    private String fileHash;

    @NotBlank
    @Size(max = 255)
    private String originalFilename;

    @NotBlank
    private String mimeType;

    @Positive
    private long fileSizeBytes;

    @NotBlank
    private String storageRef;

    @NotNull
    private IntakeChannel channel;

    @NotNull
    private Department department;

    @NotNull
    private DocumentCategory category;

    @NotNull
    private DocumentStatus status;

    private SupportedLanguage detectedLanguage;

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private Double ocrConfidence;

    @Size(max = 500)
    private String displaySummary;

    @NotBlank
    private String uploadedBy;

    @Valid
    private OcrData ocrData;

    @Valid
    private ApprovalState approvalState;

    private Instant createdAt;

    private Instant updatedAt;

    @Version
    private Long version;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OcrData {
        @Size(max = 200000)
        private String extractedText;

        @Size(max = 50)
        private Map<String, @Valid ExtractedField> extractedFields;

        private boolean fieldsVerified;
        private String verifiedBy;
        private Instant verifiedAt;
        private String extractionError;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExtractedField {
        @NotBlank
        private String label;
        private String originalValue;
        private String verifiedValue;

        @DecimalMin("0.0")
        @DecimalMax("100.0")
        private Double confidence;

        @Valid
        private OcrBoundingBox boundingBox;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApprovalState {
        private ApprovalTier tier;
        private BigDecimal totalAmount;

        @Size(max = 5)
        private List<String> stages;

        @Min(0)
        private int currentStageIndex;

        @Size(max = 5)
        private List<@Valid ApprovalStepRecord> decisions;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApprovalStepRecord {
        @NotBlank
        private String stageName;
        @NotNull
        private ApprovalDecision decision;
        @NotBlank
        private String actorId;
        private String comment;
        private Instant decidedAt;
    }
}
