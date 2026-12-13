package com.documind.common;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Find categories inside a department to prevent incorrect routing. */
public interface CategoryRepository extends MongoRepository<Category, String> {
    /** Look up a category without case differences. */
    Optional<Category> findByDepartmentCodeAndNameIgnoreCase(String departmentCode, String name);
}
