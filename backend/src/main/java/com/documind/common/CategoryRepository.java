package com.documind.common;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Find categories inside a department to prevent incorrect routing. */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    /** Look up a category without case differences. */
    Optional<Category> findByDepartmentAndNameIgnoreCase(Department department, String name);
}
