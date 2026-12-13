package com.documind.hr;

import java.time.Instant;

/** Expose only the candidate application fields used by the frontend. */
public record CandidateApplicationDto(
        String id, String trackingId, String vacancyId,
        String candidateName, String candidateEmail, Double matchScore,
        CandidateApplication.Stage stage, String remarks, Instant createdAt) {
    /** Copy public values so new database fields stay private by default. */
    public static CandidateApplicationDto from(CandidateApplication source) {
        // 1. Build an independent response for this request.
        return new CandidateApplicationDto(
                source.getId(), source.getTrackingId(), source.getVacancyId(),
                source.getCandidateName(), source.getCandidateEmail(), source.getMatchScore(),
                source.getStage(), source.getRemarks(), source.getCreatedAt());
    }
}
