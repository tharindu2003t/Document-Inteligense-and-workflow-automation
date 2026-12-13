package com.documind.admin;

import com.documind.common.*;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@Service
@Transactional
@RequiredArgsConstructor
public class AdminService {
    private final DepartmentRepository departments;
    private final CategoryRepository categories;
    private final UserRepository users;

    public List<Department> departments() {
        return departments.findAll();
    }

    public Department create(Department department) {
        Department saved = departments.save(department);
        categories.save(new Category(null, "General", saved, true, true));
        return saved;
    }

    public Category add(Long id, String name) {
        Department dept = departments.findById(id).orElseThrow(this::missing);
        if (categories.findByDepartmentAndNameIgnoreCase(dept, name).isPresent()) {
            throw new ResponseStatusException(CONFLICT, "Category already exists");
        }
        return categories.save(new Category(null, name, dept, false, true));
    }

    private Category editable(Long id) {
        Category category = categories.findById(id).orElseThrow(this::missing);
        if (category.isProtectedBucket() || "General".equalsIgnoreCase(category.getName())) {
            throw new ResponseStatusException(FORBIDDEN, "General is protected");
        }
        return category;
    }

    public void delete(Long id) {
        categories.delete(editable(id));
    }

    public void categoryStatus(Long id, boolean active) {
        editable(id).setActive(active);
    }

    public List<User> staff() {
        return users.findAll();
    }

    public void staffStatus(Long id, boolean active, String actor) {
        User user = users.findById(id).orElseThrow(this::missing);
        if (!active && actor.equals(user.getEmail())) {
            throw new ResponseStatusException(FORBIDDEN, "Cannot disable your own account");
        }
        user.setActive(active);
    }

    private ResponseStatusException missing() {
        return new ResponseStatusException(NOT_FOUND, "Record not found");
    }
}
