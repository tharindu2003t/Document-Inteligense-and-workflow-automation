package com.documind.audit;

import java.util.List;
import org.springframework.data.mongodb.repository.*;

/** Read a timeline with the newest event first, even when two timestamps match. */
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
    /** Apply either filter, both filters, or neither. */
    @Query(value = "{ '$and': [ ?#{ [0] == null ? {'_id':{'$exists':true}} : {'departmentCode': [0]} }, ?#{ [1] == null ? {'_id':{'$exists':true}} : {'trackingId': [1]} } ] }",
            sort = "{'createdAt': -1, '_id': -1}")
    List<AuditLog> history(String departmentCode, String trackingId);
}
