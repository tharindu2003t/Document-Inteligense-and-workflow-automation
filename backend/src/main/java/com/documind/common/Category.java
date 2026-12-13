package com.documind.common;

import jakarta.persistence.*;
import lombok.*;

/** Group files inside a department and protect its General bucket. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"department_id", "name"}))
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @ManyToOne(optional = false)
    @JoinColumn(name = "department_id")
    private Department department;
    private boolean protectedBucket;
    private boolean active;
}
