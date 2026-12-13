package com.documind.document;

import java.util.List;
import org.springframework.data.mongodb.repository.*;

/** Find documents by routing details or content hash and combine optional search filters. */
public interface DocumentRepository extends MongoRepository<DocumentRecord, String> {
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

    /** Return only totals so dashboard requests never load file text. */
    record Counts(String department, ClassificationSign sign, DocumentStatus status, long amount) {}

    /** Group by the three dashboard dimensions in MongoDB. */
    @Aggregation(pipeline = {
        "{ '$match': ?#{ [0] == null ? {'_id':{'$exists':true}} : {'departmentCode': [0]} } }",
        "{ '$group': { '_id': { 'department':'$departmentCode', 'sign':'$sign', 'status':'$status' }, 'amount':{'$sum':1} } }",
        "{ '$project': { '_id':0, 'department':'$_id.department', 'sign':'$_id.sign', 'status':'$_id.status', 'amount':1 } }"
    })
    List<Counts> summary(String departmentCode);
}
