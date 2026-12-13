package com.documind.common;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

/** Look up staff and prevent duplicate accounts. */
public interface UserRepository extends MongoRepository<User, String> {
    /** Find the account that owns a login email. */
    Optional<User> findByEmail(String email);
    /** Check both unique identifiers before registration. */
    boolean existsByEmailOrEmpId(String email, String empId);
}
