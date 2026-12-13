package com.documind.audit;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import java.time.Instant;
import lombok.*;

/** Keep a fixed snapshot of who changed a document and when. */
@Document(collection = "audit_logs")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AuditLog {
    @Id
    private String id;
    @Indexed
    private String trackingId;
    @Indexed
    private String departmentCode;
    private String actorEmail;
    private String actorRole;
    private String action;
    private String details;
    @CreatedDate
    @Indexed
    private Instant createdAt;

    /** Create a new entry without exposing setters for old entries. */
    AuditLog(String trackingId, String departmentCode, String email, String role, String action, String details) {
        // 1. Copy the document and actor details while the event is happening.
        this.trackingId = trackingId;
        this.departmentCode = departmentCode;
        this.actorEmail = email;
        this.actorRole = role;
        this.action = action;
        this.details = details;
    }
}
