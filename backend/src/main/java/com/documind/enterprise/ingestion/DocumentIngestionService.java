package com.documind.enterprise.ingestion;

/**
 * Shared ingestion entrypoint contract.
 * Implementation is owned by PS/2022/152 (Phases 05-09) and invoked by PS/2022/046 watchers.
 */
public interface DocumentIngestionService {

    DocumentIngestionResult ingest(DocumentIngestionCommand command);
}
