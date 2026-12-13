package com.documind.common;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Look up staff and prevent duplicate accounts. */
public interface UserRepository extends JpaRepository<User, Long> {
    /** Find the account that owns a login email. */
    Optional<User> findByEmail(String email);
    /** Check both unique identifiers before registration. */
    boolean existsByEmailOrEmpId(String email, String empId);
}
