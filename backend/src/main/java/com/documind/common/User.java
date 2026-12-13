package com.documind.common;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

/** Keep login and role details together for access checks. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    @Id
    private String id;
    @Indexed(unique = true)
    private String empId;
    private String fullName;
    @Indexed(unique = true)
    private String email;
    @JsonIgnore
    private String passwordHash;
    private Role role;
    @Indexed
    private String departmentCode;
    private boolean active;
}
