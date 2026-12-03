package com.documind.enterprise.repository;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;
import com.documind.enterprise.model.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.util.Optional;

/**
 * Data-access contract for the {@code users} collection (T-003B).
 *
 * <p>Narrow {@link Repository} base: no delete, no findAll. Returns entities that contain
 * {@code passwordHash}; services must map to {@code UserSummaryDto} before leaving the service layer.
 * Role/department filters are data access only and do not enforce authorization.
 * Not active while the Mongo auto-configuration exclusions in application.yml are in place (see T-003C).
 */
public interface UserRepository extends Repository<UserEntity, String> {

    <S extends UserEntity> S save(S user);

    Optional<UserEntity> findById(String id);

    /** Unique business lookup (unique index declared on staffId; not yet created). */
    Optional<UserEntity> findByStaffId(String staffId);

    /**
     * Case-insensitive lookup. Email is not stored in canonical lowercase by the entity, so this
     * performs a case-insensitive regex match that cannot use the plain unique index efficiently.
     * Services should normalise email before persisting (T-003C/Auth decision).
     */
    Optional<UserEntity> findByEmailIgnoreCase(String email);

    boolean existsByStaffId(String staffId);

    boolean existsByEmailIgnoreCase(String email);

    Page<UserEntity> findByDepartment(Department department, Pageable pageable);

    Page<UserEntity> findByDepartmentAndEnabled(Department department, boolean enabled, Pageable pageable);

    /** Single role (EDL-011). */
    Page<UserEntity> findByRole(UserRole role, Pageable pageable);
}
