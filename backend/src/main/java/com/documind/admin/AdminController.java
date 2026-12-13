package com.documind.admin;

import com.documind.common.*;
import java.security.Principal;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import static org.springframework.http.HttpStatus.*;

/** Accept staff and department changes through the admin API. */
@PreAuthorize("hasRole('SUPER_ADMIN')")
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService service;

    /** Require an uppercase code, mailbox and invitation code for a new department. */
    public record NewDepartment(
            @NotBlank @Pattern(regexp = "[A-Z][A-Z0-9_]{0,49}") String code,
            @NotBlank @Size(max = 150) String name,
            @Email @NotBlank @Size(max = 254) String mailboxEmail,
            @NotBlank @Size(max = 100) String inviteCode) {}
    /** Only the server decides whether a category is protected. */
    public record NewCategory(@NotBlank @Size(max = 150) String name) {}
    /** A missing flag must never silently disable an account. */
    public record Status(@NotNull Boolean active) {}

    /** List available departments. */
    @GetMapping("/departments")
    public List<DepartmentDto> departments() {
        // 1. Read the department records.
        return service.departments().stream().map(DepartmentDto::from).toList();
    }

    /** Set up a department with its default bucket. */
    @PostMapping("/departments")
    @ResponseStatus(CREATED)
    public DepartmentDto create(@Valid @RequestBody NewDepartment input) {
        // 1. Save the new department.
        return DepartmentDto.from(service.create(new Department(null, input.code(), input.name().strip(),
                input.mailboxEmail().toLowerCase(Locale.ROOT), input.inviteCode(), true)));
    }

    /** Add a normal category. */
    @PostMapping("/departments/{id}/categories")
    @ResponseStatus(CREATED)
    public CategoryDto add(@PathVariable String id, @Valid @RequestBody NewCategory input) {
        // 1. Identify the department and requested category.
        return CategoryDto.from(service.add(id, input.name().strip()));
    }

    /** Enable or disable a normal category. */
    @PatchMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void categoryStatus(@PathVariable String id, @Valid @RequestBody Status status) {
        // 1. Check that the category can be changed.
        service.categoryStatus(id, status.active());
    }

    /** Remove an editable category. */
    @DeleteMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void delete(@PathVariable String id) {
        // 1. Apply the protection check before deletion.
        service.delete(id);
    }

    /** List staff for account management. */
    @GetMapping("/staff")
    public List<UserResponseDto> staff() {
        // 1. Read staff records without sending passwords.
        return service.staff().stream().map(UserResponseDto::from).toList();
    }

    /** Update access for a staff member. */
    @PatchMapping("/staff/{id}")
    @ResponseStatus(NO_CONTENT)
    public void staffStatus(@PathVariable String id, @Valid @RequestBody Status status, Principal actor) {
        // 1. Identify the target account and the caller.
        service.staffStatus(id, status.active(), actor == null ? "" : actor.getName());
    }
}
