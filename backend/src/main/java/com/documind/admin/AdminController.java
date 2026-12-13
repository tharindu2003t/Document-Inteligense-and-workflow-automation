package com.documind.admin;

import com.documind.common.*;
import java.security.Principal;
import java.util.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static org.springframework.http.HttpStatus.*;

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

    @GetMapping("/departments")
    public List<Department> departments() {
        return service.departments();
    }

    @PostMapping("/departments")
    @ResponseStatus(CREATED)
    public Department create(@Valid @RequestBody NewDepartment input) {
        return service.create(new Department(null, input.code(), input.name().strip(),
                input.mailboxEmail().toLowerCase(Locale.ROOT), input.inviteCode(), true));
    }

    @PostMapping("/departments/{id}/categories")
    @ResponseStatus(CREATED)
    public Category add(@PathVariable Long id, @Valid @RequestBody NewCategory input) {
        return service.add(id, input.name().strip());
    }

    @PatchMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void categoryStatus(@PathVariable Long id, @Valid @RequestBody Status status) {
        service.categoryStatus(id, status.active());
    }

    @DeleteMapping("/categories/{id}")
    @ResponseStatus(NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/staff")
    public List<User> staff() {
        return service.staff();
    }

    @PatchMapping("/staff/{id}")
    @ResponseStatus(NO_CONTENT)
    public void staffStatus(@PathVariable Long id, @Valid @RequestBody Status status, Principal actor) {
        service.staffStatus(id, status.active(), actor.getName());
    }
}
