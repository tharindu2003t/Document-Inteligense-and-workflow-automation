package com.documind.document;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/** Keep the original file details and review result together so each upload is traceable. */
@Entity
@Table(name = "documents")
@Getter @Setter
public class DocumentRecord {
    @Id
    @SequenceGenerator(name = "doc_ids", sequenceName = "document_ids", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "doc_ids")
    private Long id;
    @Column(unique = true, nullable = false, updatable = false)
    private String trackingId;
    private String departmentCode;
    private String categoryName;
    @Enumerated(EnumType.STRING)
    private ClassificationSign sign;
    private double confidence;
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    private String senderEmail;
    @Column(length = 1000)
    private String subject;
    private String originalFileName;
    private String mimeType;
    private long fileSize;
    @Column(length = 64, updatable = false)
    private String sha256Hash;
    @JsonIgnore
    @Column(updatable = false, length = 2048)
    private String storagePath;
    @Lob
    private String extractedText;
    @Lob
    private String extractedFieldsJson;
    @Column(length = 4000)
    private String remarks;
    @CreationTimestamp
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;
    @Version @JsonIgnore
    private Long version;

    /** Use the database sequence so simultaneous uploads get different tracking numbers. */
    @PrePersist
    void assignTrackingId() {
        // 1. Start at DM-1001 and keep the number fixed after insert.
        trackingId = "DM-" + (1000L + id);
    }
}
