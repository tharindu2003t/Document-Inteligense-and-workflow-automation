package com.documind.hr;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import java.time.Instant;
import lombok.*;

/** Describe a job so HR can connect candidates to its requirements. */
@Document(collection = "job_vacancies")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class JobVacancy {
    /** Only open jobs accept new applications. */
    public enum Status { OPEN, CLOSED }

    @Id
    private String id;
    @Indexed(unique = true)
    private String vacancyCode;
    private String title;
    @Indexed
    private String departmentCode;
    private String requiredSkills;
    private int minExperienceYears;
    @Indexed
    private Status status;
    @CreatedDate
    @Indexed
    private Instant createdAt;

    /** Copy validated vacancy details without allowing a caller to set the database ID. */
    JobVacancy(String code, String title, String department, String skills, int years, Status status) {
        // 1. Store the job requirements and default new vacancies to open.
        this.vacancyCode = code;
        this.title = title;
        this.departmentCode = department;
        this.requiredSkills = skills;
        this.minExperienceYears = years;
        this.status = status == null ? Status.OPEN : status;
    }
}
