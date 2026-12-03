package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.SupportedLanguage;
import jakarta.validation.constraints.Size;

/**
 * Query filter contract for paginated document search across department, language, status, and keyword.
 */
public record DocumentFilterCriteria(
        Department department,
        SupportedLanguage language,
        DocumentStatus status,
        @Size(max = 100) String query
) {
}
