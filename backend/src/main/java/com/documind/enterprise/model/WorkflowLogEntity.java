package com.documind.enterprise.model;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.domain.WorkflowStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

/**
 * Persistent cross-department workflow log mapped to "workflow_logs".
 * Referenced by documentId to avoid unbounded arrays inside DocumentEntity.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "workflow_logs")
@CompoundIndexes({
        @CompoundIndex(name = "idx_wf_doc_updated", def = "{'documentId': 1, 'updatedAt': -1}"),
        @CompoundIndex(name = "idx_wf_status_updated", def = "{'status': 1, 'updatedAt': -1}")
})
public class WorkflowLogEntity {

    @Id
    private String id;

    @NotBlank
    @Size(max = 64)
    @Indexed(unique = true)
    private String wfCode;

    @NotBlank
    @Size(max = 64)
    private String documentId;

    @NotBlank
    @Size(max = 64)
    private String documentCode;

    @NotBlank
    @Size(max = 255)
    private String documentTitle;

    private SupportedLanguage language;

    @NotNull
    private IntakeChannel sourceChannel;

    @NotNull
    private Department fromDepartment;

    @NotNull
    private Department toDepartment;

    @NotBlank
    @Size(max = 500)
    private String summary;

    @NotNull
    private WorkflowStatus status;

    @NotEmpty
    @Size(max = 10)
    private List<@NotNull @Valid WorkflowStep> steps;

    private Instant createdAt;

    private Instant updatedAt;

    @Version
    private Long version;

    @AssertTrue(message = "updatedAt must not precede createdAt")
    public boolean isTemporalOrderValid() {
        return createdAt == null || updatedAt == null || !updatedAt.isBefore(createdAt);
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkflowStep {
        @NotBlank
        @Size(max = 120)
        private String title;
        @NotBlank
        @Size(max = 500)
        private String description;
        @NotBlank
        @Size(max = 32)
        private String state;
        private Instant completedAt;
    }
}
