package com.documind.hr;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Store candidate applications so HR can review one job at a time. */
public interface CandidateApplicationRepository extends MongoRepository<CandidateApplication, String> {
    /** Select candidates by the linked vacancy ID. */
    List<CandidateApplication> findByVacancyId(String vacancyId);
}
