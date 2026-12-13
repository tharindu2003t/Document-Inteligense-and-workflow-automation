package com.documind.document;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import java.time.Instant;
import lombok.*;

/** Keep the original file details and review result together so each upload is traceable. */
@Document(collection = "documents")
@Getter @Setter
public class DocumentRecord {
    @Id
    private String id;
    @Indexed(unique = true)
    private String trackingId;
    @Indexed
    private String departmentCode;
    @Indexed
    private String categoryName;
    @Indexed
    private ClassificationSign sign;
    private double confidence;
    @Indexed
    private DocumentStatus status;
    private String senderEmail;
    private String subject;
    private String originalFileName;
    private String mimeType;
    private long fileSize;
    @Indexed
    private String sha256Hash;
    @JsonIgnore
    private String storagePath;
    private String extractedText;
    private String extractedFieldsJson;
    private String remarks;
    @CreatedDate
    @Indexed
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
    @Version @JsonIgnore
    private Long version;
}
