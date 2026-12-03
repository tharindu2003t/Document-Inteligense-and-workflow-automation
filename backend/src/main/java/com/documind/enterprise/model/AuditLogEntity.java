package com.documind.enterprise.model;

import com.documind.enterprise.domain.AuditOutcome;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

/**
 * Append-oriented audit event entity mapped to the "audit_logs" MongoDB collection.
 * Must never store plaintext passwords, JWTs, credentials, or complete sensitive document contents.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "audit_logs")
@CompoundIndexes({
        @CompoundIndex(name = "idx_audit_target_ts", def = "{'targetId': 1, 'timestamp': -1}"),
        @CompoundIndex(name = "idx_audit_actor_ts", def = "{'actorId': 1, 'timestamp': -1}")
})
public class AuditLogEntity {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)
    private String eventId;

    @NotNull
    @Indexed
    private Instant timestamp;

    @NotBlank
    private String actorId;

    private UserRole actorRole;

    private Department department;

    @NotBlank
    private String action;

    @NotBlank
    private String targetEntity;

    @NotBlank
    private String targetId;

    @NotNull
    private AuditOutcome outcome;

    private String requestId;

    @Size(max = 20)
    private Map<String, String> safeMetadata;
}
