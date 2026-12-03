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
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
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

    /**
     * Matches spring.servlet.multipart.max-file-size=20MB (20 MiB = 20,971,520 bytes) in application.yml.
     */
    public static final long MAX_FILE_SIZE_BYTES = 20L * 1024L * 1024L;

    @Id
    private String id;

    @NotBlank
    @Size(max = 64)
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
    @Size(max = 127)
    private String mimeType;

    @Positive
    @Max(MAX_FILE_SIZE_BYTES)
    private long fileSizeBytes;

    @NotBlank
    @Size(max = 128)
    @Pattern(
            regexp = "^\\d{4}/(0[1-9]|1[0-2])/[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}(\\.[a-z0-9]{1,10})?$",
            message = "storageRef must be a controlled relative YYYY/MM/<uuid>[.ext] reference"
    )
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

    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private Double classificationConfidence;

    @Size(max = 500)
    private String triageReason;

    @Size(max = 500)
    private String displaySummary;

    @NotBlank
    @Size(max = 64)
    private String uploadedBy;

    @Valid
    private OcrData ocrData;

    @Valid
    private ApprovalState approvalState;

    private Instant createdAt;

    private Instant updatedAt;

    @Version
    private Long version;

    @AssertTrue(message = "ocrConfidence must be a finite number")
    public boolean isOcrConfidenceFinite() {
        return ocrConfidence == null || Double.isFinite(ocrConfidence);
    }

    @AssertTrue(message = "classificationConfidence must be a finite number")
    public boolean isClassificationConfidenceFinite() {
        return classificationConfidence == null || Double.isFinite(classificationConfidence);
    }

    @AssertTrue(message = "updatedAt must not precede createdAt")
    public boolean isTemporalOrderValid() {
        return createdAt == null || updatedAt == null || !updatedAt.isBefore(createdAt);
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OcrData {
        @Size(max = 200000)
        private String extractedText;

        @Size(max = 50)
        private Map<@NotBlank @Size(max = 64) String, @NotNull @Valid ExtractedField> extractedFields;

        private boolean fieldsVerified;
        @Size(max = 64)
        private String verifiedBy;
        private Instant verifiedAt;
        @Size(max = 1000)
        private String extractionError;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExtractedField {
        @NotBlank
        @Size(max = 100)
        private String label;
        @Size(max = 4000)
        private String originalValue;
        @Size(max = 4000)
        private String verifiedValue;

        @DecimalMin("0.0")
        @DecimalMax("100.0")
        private Double confidence;

        @Valid
        private OcrBoundingBox boundingBox;

        @AssertTrue(message = "field confidence must be a finite number")
        public boolean isConfidenceFinite() {
            return confidence == null || Double.isFinite(confidence);
        }
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApprovalState {
        private ApprovalTier tier;

        @DecimalMin("0.00")
        @Digits(integer = 15, fraction = 2)
        private BigDecimal totalAmount;

        @Size(max = 5)
        private List<@NotBlank @Size(max = 80) String> stages;

        @Min(0)
        private int currentStageIndex;

        @Size(max = 5)
        private List<@NotNull @Valid ApprovalStepRecord> decisions;

        @AssertTrue(message = "currentStageIndex must be within configured approval stages bounds")
        public boolean isCurrentStageIndexWithinBounds() {
            if (stages == null || stages.isEmpty()) {
                return currentStageIndex == 0;
            }
            return currentStageIndex < stages.size();
        }
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApprovalStepRecord {
        @NotBlank
        @Size(max = 80)
        private String stageName;
        @NotNull
        private ApprovalDecision decision;
        @NotBlank
        @Size(max = 64)
        private String actorId;
        @Size(max = 500)
        private String comment;
        private Instant decidedAt;
    }
}
