package com.documind.hr;

import org.springframework.data.mongodb.repository.MongoRepository;

/** Store vacancies and look up the job selected by an applicant. */
public interface JobVacancyRepository extends MongoRepository<JobVacancy, String> {}
