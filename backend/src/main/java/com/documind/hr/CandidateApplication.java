package com.documind.hr;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

/** Keep a candidate's progress for one vacancy and link it to the outbox. */
@Document(collection = "candidate_applications")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CandidateApplication {
    /** HR moves an application through these recruitment steps. */
    public enum Stage { APPLIED, SHORTLISTED, INTERVIEW, OFFERED, REJECTED }

    @Id
    private String id;
    @Indexed
    private String trackingId;
    @Indexed
    private String vacancyId;
    private String candidateName;
    private String candidateEmail;
    private Double matchScore;
    private Stage stage;
    private String remarks;
    @CreatedDate
    @Indexed
    private Instant createdAt;

    /** Preserve the CV tracking number when HR supplies one. */
    CandidateApplication(JobVacancy vacancy, String tracking, String name, String email,
                         Double score, Stage stage, String remarks) {
        // 1. Generate a separate reference for applications without an uploaded CV.
        this.trackingId = tracking == null || tracking.isBlank() ? "HR-" + UUID.randomUUID() : tracking;
        this.vacancyId = vacancy.getId();
        // 2. Leave missing scores unset until HR evaluates the candidate.
        this.candidateName = name;
        this.candidateEmail = email;
        this.matchScore = score;
        this.stage = stage == null ? Stage.APPLIED : stage;
        this.remarks = remarks;
    }
}
