package com.documind.hr;

import com.documind.common.*;
import com.documind.notification.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

/** Give HR a starting API for vacancies, candidate records and stage updates. */
@RestController
@RequestMapping("/api/hr")
@RequiredArgsConstructor
public class HrAtsController {
    private final JobVacancyRepository jobs;
    private final CandidateApplicationRepository applications;
    private final DepartmentRepository departments;
    private final NotificationService notifications;

    /** Accept job details while the database supplies the ID and creation time. */
    public record VacancyInput(@NotBlank @Size(max=255) String vacancyCode,
            @NotBlank @Size(max=255) String title, @NotBlank String departmentCode,
            @Size(max=4000) String requiredSkills, @Min(0) int minExperienceYears, JobVacancy.Status status) {}

    /** Check the recipient and score before storing a candidate. */
    public record CandidateInput(@Size(max=255) String trackingId, @NotBlank String vacancyId,
            @NotBlank @Size(max=255) String candidateName, @NotBlank @Email @Size(max=255) String candidateEmail,
            @DecimalMin("0") @DecimalMax("100") Double matchScore, CandidateApplication.Stage stage,
            @Size(max=4000) String remarks) {}

    /** List open and closed vacancies for HR. */
    @GetMapping("/vacancies")
    public List<JobVacancyDto> vacancies() {
        // 1. Return the saved jobs.
        return jobs.findAll().stream().map(JobVacancyDto::from).toList();
    }

    /** Attach each job to a known department. */
    @PostMapping("/vacancies")
    @ResponseStatus(CREATED)
    public JobVacancyDto create(@Valid @RequestBody VacancyInput input) {
        // 1. Check the department before creating the job.
        Department dept = departments.findByCode(input.departmentCode()).filter(Department::isActive)
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid department"));
        // 2. Save only the validated values.
        return JobVacancyDto.from(jobs.save(new JobVacancy(input.vacancyCode().strip(), input.title().strip(), dept.getCode(),
                input.requiredSkills(), input.minExperienceYears(), input.status())));
    }

    /** Filter applications when HR selects a vacancy. */
    @GetMapping("/candidates")
    public List<CandidateApplicationDto> candidates(@RequestParam(required = false) String vacancyId) {
        // 1. Skip the filter when HR wants all applications.
        return (vacancyId == null ? applications.findAll() : applications.findByVacancyId(vacancyId)).stream().map(CandidateApplicationDto::from).toList();
    }

    /** Save the application and its stage notification together. */
    @PostMapping("/candidates")
    @ResponseStatus(CREATED)
    @Transactional
    public CandidateApplicationDto apply(@Valid @RequestBody CandidateInput input) {
        // 1. Refuse missing or closed vacancies.
        var job = jobs.findById(input.vacancyId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Vacancy not found"));
        if (job.getStatus() != JobVacancy.Status.OPEN) {
            throw new ResponseStatusException(CONFLICT, "Vacancy is closed");
        }
        // 2. Save the candidate and use the job's department for outbox filtering.
        var candidate = applications.save(new CandidateApplication(job, input.trackingId(), input.candidateName(),
                input.candidateEmail(), input.matchScore(), input.stage(), input.remarks()));
        // 3. Keep internal scores and remarks out of the candidate email.
        notifications.queue(candidate.getTrackingId(), job.getDepartmentCode(), candidate.getCandidateEmail(),
                NotificationStage.STAGE_3_HR_CANDIDATE_UPDATE, "Application update",
                "Your application for " + job.getTitle() + " is at stage " + candidate.getStage() + ".");
        return CandidateApplicationDto.from(candidate);
    }
}
