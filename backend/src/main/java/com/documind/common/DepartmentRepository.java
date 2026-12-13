package com.documind.common;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Look up a department by its stable code. */
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    /** Find the department chosen at login. */
    Optional<Department> findByCode(String code);
}
