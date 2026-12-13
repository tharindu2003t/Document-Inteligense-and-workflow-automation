package com.documind.admin;

import com.documind.common.*;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

/** Enforce department and staff rules before changing the database. */
@Service
@Transactional
@RequiredArgsConstructor
public class AdminService {
    private final DepartmentRepository departments;
    private final CategoryRepository categories;
    private final UserRepository users;

    /** List available departments. */
    public List<Department> departments() {
        // 1. Read the department records.
        return departments.findAll();
    }

    /** Set up a department with its default bucket. */
    public Department create(Department department) {
        // 1. Save the new department.
        Department saved = departments.save(department);
        // 2. Create the protected bucket in the same transaction.
        categories.save(new Category(null, "General", saved.getCode(), true, true));
        return saved;
    }

    /** Add a normal category. */
    public Category add(String id, String name) {
        // 1. Identify the department and requested category.
        Department dept = departments.findById(id).orElseThrow(this::missing);
        if (categories.findByDepartmentCodeAndNameIgnoreCase(dept.getCode(), name).isPresent()) {
            throw new ResponseStatusException(CONFLICT, "Category already exists");
        }
        return categories.save(new Category(null, name, dept.getCode(), false, true));
    }

    /** Protect the mandatory General bucket. */
    private Category editable(String id) {
        // 1. Find the category by ID.
        Category category = categories.findById(id).orElseThrow(this::missing);
        // 2. Refuse changes to General.
        if (category.isProtectedBucket() || "General".equalsIgnoreCase(category.getName())) {
            throw new ResponseStatusException(FORBIDDEN, "General is protected");
        }
        return category;
    }

    /** Remove an editable category. */
    public void delete(String id) {
        // 1. Apply the protection check before deletion.
        categories.delete(editable(id));
    }

    /** Enable or disable a normal category. */
    public void categoryStatus(String id, boolean active) {
        // 1. Check that the category can be changed.
        Category category = editable(id);
        category.setActive(active);
        categories.save(category);
    }

    /** List staff for account management. */
    public List<User> staff() {
        // 1. Read staff records without sending passwords.
        return users.findAll();
    }

    /** Update access for a staff member. */
    public void staffStatus(String id, boolean active, String actor) {
        // 1. Identify the target account and the caller.
        User user = users.findById(id).orElseThrow(this::missing);
        // 2. Prevent accidental self-lockout.
        if (!active && actor.equals(user.getEmail())) {
            throw new ResponseStatusException(FORBIDDEN, "Cannot disable your own account");
        }
        user.setActive(active);
        users.save(user);
    }

    /** Report a missing record. */
    private ResponseStatusException missing() {
        // 1. Use HTTP 404 for an unknown ID.
        return new ResponseStatusException(NOT_FOUND, "Record not found");
    }
}
