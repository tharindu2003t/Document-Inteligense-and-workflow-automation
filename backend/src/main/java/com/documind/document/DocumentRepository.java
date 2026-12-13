package com.documind.document;

import java.util.List;
import org.springframework.data.jpa.repository.*;

/** Find documents by routing details or content hash and combine optional search filters. */
public interface DocumentRepository extends JpaRepository<DocumentRecord, Long>,
        JpaSpecificationExecutor<DocumentRecord> {
    /** Find everything sent to one department. */
    List<DocumentRecord> findByDepartmentCode(String departmentCode);
    /** Find documents filed together. */
    List<DocumentRecord> findByDepartmentCodeAndCategoryName(String departmentCode, String categoryName);
    /** Find documents with the same classification colour. */
    List<DocumentRecord> findBySign(ClassificationSign sign);
    /** Find records waiting for the same review step. */
    List<DocumentRecord> findByStatus(DocumentStatus status);
    /** Locate repeat uploads without relying on filenames. */
    List<DocumentRecord> findBySha256Hash(String sha256Hash);
}
