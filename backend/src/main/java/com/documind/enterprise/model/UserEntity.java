package com.documind.enterprise.model;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Set;

/**
 * Persistent user account entity mapped to the "users" MongoDB collection.
 * Never expose this entity or passwordHash directly in REST responses.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class UserEntity {

    @Id
    private String id;

    @NotBlank
    @Size(max = 64)
    @Indexed(unique = true)
    private String staffId;

    @NotBlank
    @Email
    @Size(max = 254)
    @Indexed(unique = true)
    private String email;

    @NotBlank
    @Size(max = 255)
    @JsonIgnore
    private String passwordHash;

    @NotBlank
    @Size(max = 120)
    private String fullName;

    @NotNull
    private Department department;

    @NotEmpty
    @Size(min = 1, max = 7)
    private Set<@NotNull UserRole> roles;

    @Builder.Default
    private boolean enabled = true;

    private Instant createdAt;

    private Instant updatedAt;

    @AssertTrue(message = "updatedAt must not precede createdAt")
    public boolean isTemporalOrderValid() {
        return createdAt == null || updatedAt == null || !updatedAt.isBefore(createdAt);
    }

    @Override
    public String toString() {
        return "UserEntity{id='" + id + "', staffId='" + staffId + "', department=" + department
                + ", roles=" + roles + ", enabled=" + enabled + "}";
    }
}
