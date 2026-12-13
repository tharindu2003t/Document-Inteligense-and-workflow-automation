package com.documind.common;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Look up a department by its stable code. */
public interface DepartmentRepository extends MongoRepository<Department, String> {
    /** Find the department chosen at login. */
    Optional<Department> findByCode(String code);
}
