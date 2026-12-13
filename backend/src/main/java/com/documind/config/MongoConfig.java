package com.documind.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.*;
import org.springframework.data.mongodb.*;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/** Fill timestamps and support transactions on MongoDB replica sets. */
@Configuration
@EnableMongoAuditing
public class MongoConfig {
    /** Enable this for Atlas, Docker or an embedded replica set. Standalone writes commit individually. */
    @Bean
    @ConditionalOnProperty(name = "documind.mongo.transactions", havingValue = "true")
    MongoTransactionManager transactionManager(MongoDatabaseFactory factory) {
        // 1. Share a session so @Transactional saves the document, audit and email together.
        return new MongoTransactionManager(factory);
    }
}
