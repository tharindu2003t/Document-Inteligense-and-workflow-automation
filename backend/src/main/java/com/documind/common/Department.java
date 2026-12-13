package com.documind.common;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

/** Store a team’s mailbox and invite code for intake and registration. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String code;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false, unique = true)
    private String mailboxEmail;
    @JsonIgnore
    @Column(nullable = false, unique = true)
    private String inviteCode;
    private boolean active;
}
