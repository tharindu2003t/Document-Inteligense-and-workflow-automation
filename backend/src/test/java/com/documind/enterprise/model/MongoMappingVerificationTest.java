package com.documind.enterprise.model;

import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.core.mapping.MongoPersistentEntity;
import org.springframework.data.mongodb.core.mapping.MongoPersistentProperty;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies Spring Data MongoDB entity metadata mapping without connecting to a live MongoDB server.
 */
class MongoMappingVerificationTest {

    private MongoMappingContext createConfiguredMappingContext() {
        MongoMappingContext context = new MongoMappingContext();
        context.setSimpleTypeHolder(new MongoCustomConversions(List.of()).getSimpleTypeHolder());
        context.afterPropertiesSet();
        return context;
    }

    @Test
    void mongoMappingContextMapsAllFourCollectionsIdsAndVersions() {
        MongoMappingContext context = createConfiguredMappingContext();

        MongoPersistentEntity<?> userMeta = context.getRequiredPersistentEntity(UserEntity.class);
        MongoPersistentEntity<?> docMeta = context.getRequiredPersistentEntity(DocumentEntity.class);
        MongoPersistentEntity<?> wfMeta = context.getRequiredPersistentEntity(WorkflowLogEntity.class);
        MongoPersistentEntity<?> auditMeta = context.getRequiredPersistentEntity(AuditLogEntity.class);

        assertThat(userMeta.getCollection()).isEqualTo("users");
        assertThat(docMeta.getCollection()).isEqualTo("documents");
        assertThat(wfMeta.getCollection()).isEqualTo("workflow_logs");
        assertThat(auditMeta.getCollection()).isEqualTo("audit_logs");

        assertThat(userMeta.getRequiredIdProperty().getName()).isEqualTo("id");
        assertThat(docMeta.getRequiredIdProperty().getName()).isEqualTo("id");
        assertThat(wfMeta.getRequiredIdProperty().getName()).isEqualTo("id");
        assertThat(auditMeta.getRequiredIdProperty().getName()).isEqualTo("id");

        assertThat(userMeta.getPersistentProperty("role")).isNotNull();
        assertThat(userMeta.getPersistentProperty("roles")).isNull();

        MongoPersistentProperty docVersion = docMeta.getVersionProperty();
        MongoPersistentProperty wfVersion = wfMeta.getVersionProperty();
        assertThat(docVersion).isNotNull();
        assertThat(docVersion.getName()).isEqualTo("version");
        assertThat(wfVersion).isNotNull();
        assertThat(wfVersion.getName()).isEqualTo("version");
    }

    @Test
    void mongoMappingContextRecognizesEmbeddedDocumentStructures() {
        MongoMappingContext context = createConfiguredMappingContext();

        MongoPersistentEntity<?> docMeta = context.getRequiredPersistentEntity(DocumentEntity.class);
        assertThat(docMeta.getPersistentProperty("ocrData")).isNotNull();
        assertThat(docMeta.getPersistentProperty("approvalState")).isNotNull();
        assertThat(docMeta.getPersistentProperty("detectedLanguage")).isNotNull();
        assertThat(docMeta.getPersistentProperty("classificationConfidence")).isNotNull();
        assertThat(docMeta.getPersistentProperty("triageReason")).isNotNull();
        assertThat(docMeta.getPersistentProperty("createdAt")).isNotNull();

        MongoPersistentEntity<?> ocrMeta = context.getRequiredPersistentEntity(DocumentEntity.OcrData.class);
        assertThat(ocrMeta.getPersistentProperty("extractedFields")).isNotNull();

        MongoPersistentEntity<?> approvalMeta = context.getRequiredPersistentEntity(DocumentEntity.ApprovalState.class);
        assertThat(approvalMeta.getPersistentProperty("totalAmount")).isNotNull();
        assertThat(approvalMeta.getPersistentProperty("decisions")).isNotNull();
    }
}
