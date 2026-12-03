package com.documind.enterprise.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Foundation-only startup guard: adding repository interfaces must not activate any Mongo infrastructure.
 */
@SpringBootTest
@ActiveProfiles("test")
class RepositoryActivationSafetyTest {

    @Autowired
    ApplicationContext context;

    @Autowired
    Environment environment;

    @Test
    void noRepositoryProxyMongoClientOrTemplateBeansExistWhilePersistenceIsDisabled() {
        assertThat(context.getBeanNamesForType(UserRepository.class)).isEmpty();
        assertThat(context.getBeanNamesForType(DocumentRepository.class)).isEmpty();
        assertThat(context.getBeanNamesForType(WorkflowLogRepository.class)).isEmpty();
        assertThat(context.getBeanNamesForType(AuditLogRepository.class)).isEmpty();
        assertThat(context.getBeanNamesForType(com.mongodb.client.MongoClient.class)).isEmpty();
        assertThat(context.getBeanNamesForType(org.springframework.data.mongodb.core.MongoTemplate.class)).isEmpty();
    }

    @Test
    void automaticIndexCreationRemainsDisabled() {
        assertThat(environment.getProperty("spring.data.mongodb.auto-index-creation")).isEqualTo("false");
    }
}
