package com.documind.notification;

import java.util.List;
import org.springframework.data.mongodb.repository.*;

/** Find outgoing mail for the whole organization or one department. */
public interface EmailOutboxRepository extends MongoRepository<EmailOutbox, String> {
    /** Show the newest messages first. */
    @Query(value = "{ '$and': [ ?#{ [0] == null ? {'_id':{'$exists':true}} : {'departmentCode': [0]} } ] }",
            sort = "{'createdAt': -1, '_id': -1}")
    List<EmailOutbox> messages(String departmentCode);
}
