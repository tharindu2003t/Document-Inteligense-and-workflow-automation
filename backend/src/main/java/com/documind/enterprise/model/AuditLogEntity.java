package com.documind.enterprise.model;

import com.documind.enterprise.domain.AuditOutcome;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;
import jakarta.validation.constraints.AssertTrue;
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
import java.util.Locale;
import java.util.Map;
import java.util.Set;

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

    private static final Set<String> FORBIDDEN_METADATA_KEY_TOKENS = Set.of(
            "password", "passwordhash", "secret", "token", "jwt",
            "authorization", "apikey", "rawocr", "extractedtext"
    );

    @Id
    private String id;

    @NotBlank
    @Size(max = 64)
    @Indexed(unique = true)
    private String eventId;

    @NotNull
    @Indexed
    private Instant timestamp;

    @NotBlank
    @Size(max = 64)
    private String actorId;

    private UserRole actorRole;

    private Department department;

    @NotBlank
    @Size(max = 80)
    private String action;

    @NotBlank
    @Size(max = 64)
    private String targetEntity;

    @NotBlank
    @Size(max = 64)
    private String targetId;

    @NotNull
    private AuditOutcome outcome;

    @Size(max = 64)
    private String requestId;

    @Size(max = 20)
    private Map<@NotBlank @Size(max = 64) String, @NotNull @Size(max = 512) String> safeMetadata;

    @AssertTrue(message = "safeMetadata must not contain sensitive credential, token, or raw OCR keys or bearer token values")
    public boolean isSafeMetadataClean() {
        if (safeMetadata == null || safeMetadata.isEmpty()) {
            return true;
        }
        for (Map.Entry<String, String> entry : safeMetadata.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String normalizedKey = key.toLowerCase(Locale.ROOT).replace("_", "").replace("-", "");
                for (String forbidden : FORBIDDEN_METADATA_KEY_TOKENS) {
                    if (normalizedKey.contains(forbidden)) {
                        return false;
                    }
                }
            }
            String value = entry.getValue();
            if (value != null && value.trim().toLowerCase(Locale.ROOT).startsWith("bearer ")) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "AuditLogEntity{id='" + id + "', eventId='" + eventId + "', timestamp=" + timestamp
                + ", actorId='" + actorId + "', action='" + action + "', targetEntity='" + targetEntity
                + "', targetId='" + targetId + "', outcome=" + outcome + "}";
    }
}
