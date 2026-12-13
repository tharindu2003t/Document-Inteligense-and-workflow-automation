package com.documind.admin;

import com.documind.common.*;
import java.security.Principal;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static org.springframework.http.HttpStatus.*;

/** Accept staff and department changes through the admin API. */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService service;

    public record NewDepartment(
            @NotBlank @Pattern(regexp = "[A-Z][A-Z0-9_]{0,49}") String code,
            @NotBlank @Size(max = 150) String name,
            @Email @NotBlank @Size(max = 254) String mailboxEmail,
            @NotBlank @Size(max = 100) String inviteCode) {}
    public record NewCategory(@NotBlank @Size(max = 150) String name) {}
    public record Status(@NotNull Boolean active) {}

    /** List available departments. */
    @GetMapping("/departments")
    public List<Department> departments() {
        // 1. Read the department records.
        return service.departments();
    }

    /** Set up a department with its default bucket. */
    @PostMapping("/departments")
    @ResponseStatus(CREATED)
    public Department create(@Valid @RequestBody NewDepartment input) {
        // 1. Save the new department.
        return service.create(new Department(null, input.code(), input.name().strip(),
                input.mailboxEmail().toLowerCase(Locale.ROOT), input.inviteCode(), true));
    }

    /** Add a normal category. */
    @PostMapping("/departments/{id}/categories")
    @ResponseStatus(CREATED)
    public Category add(@PathVariable Long id, @Valid @RequestBody NewCategory input) {
        // 1. Identify the department and requested category.
        return service.add(id, input.name().strip());
    }

    /** Enable or disable a normal category. */
    @PatchMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void categoryStatus(@PathVariable Long id, @Valid @RequestBody Status status) {
        // 1. Check that the category can be changed.
        service.categoryStatus(id, status.active());
    }

    /** Remove an editable category. */
    @DeleteMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void delete(@PathVariable Long id) {
        // 1. Apply the protection check before deletion.
        service.delete(id);
    }

    /** List staff for account management. */
    @GetMapping("/staff")
    public List<User> staff() {
        // 1. Read staff records without sending passwords.
        return service.staff();
    }

    /** Update access for a staff member. */
    @PatchMapping("/staff/{id}")
    @ResponseStatus(NO_CONTENT)
    public void staffStatus(@PathVariable Long id, @Valid @RequestBody Status status, Principal actor) {
        // 1. Identify the target account and the caller.
        service.staffStatus(id, status.active(), actor == null ? "" : actor.getName());
    }
}
