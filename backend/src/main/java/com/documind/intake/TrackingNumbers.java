package com.documind.intake;

import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.mongodb.core.*;
import org.springframework.data.mongodb.core.query.*;
import org.springframework.stereotype.Service;

/** Allocate a readable reference independently of MongoDB's string ID. */
@Service
@RequiredArgsConstructor
public class TrackingNumbers {
    private final MongoTemplate mongo;

    /** Increment one counter atomically so two uploads cannot take the same number. */
    public String next() {
        // 1. Create the counter on first use and read its value after incrementing.
        Document result = mongo.findAndModify(Query.query(Criteria.where("_id").is("documents")),
                new Update().inc("value", 1L), FindAndModifyOptions.options().upsert(true).returnNew(true),
                Document.class, "counters");
        // 2. Keep the existing tracking format.
        return format(result.getLong("value"));
    }

    /** Start the visible sequence at DM-1001. */
    public static String format(long number) {
        // 1. Add the project prefix and starting offset.
        return "DM-" + (1000L + number);
    }
}
