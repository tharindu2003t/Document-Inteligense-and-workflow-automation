package com.documind.common;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

/** Store a team's mailbox and invite code for intake and registration. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "departments")
public class Department {
    @Id
    private String id;
    @Indexed(unique = true)
    private String code;
    private String name;
    @Indexed(unique = true)
    private String mailboxEmail;
    @JsonIgnore
    @Indexed(unique = true)
    private String inviteCode;
    private boolean active;
}
