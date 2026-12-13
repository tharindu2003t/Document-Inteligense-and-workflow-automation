package com.documind.hr;

import java.time.Instant;

/** Expose only the job vacancy fields used by the frontend. */
public record JobVacancyDto(
        String id, String vacancyCode, String title,
        String departmentCode, String requiredSkills, int minExperienceYears,
        JobVacancy.Status status, Instant createdAt) {
    /** Copy public values so new database fields stay private by default. */
    public static JobVacancyDto from(JobVacancy source) {
        // 1. Build an independent response for this request.
        return new JobVacancyDto(
                source.getId(), source.getVacancyCode(), source.getTitle(),
                source.getDepartmentCode(), source.getRequiredSkills(), source.getMinExperienceYears(),
                source.getStatus(), source.getCreatedAt());
    }
}
