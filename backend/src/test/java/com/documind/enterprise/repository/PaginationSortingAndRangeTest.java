package com.documind.enterprise.repository;

import com.documind.enterprise.repository.query.SafePageRequest;
import com.documind.enterprise.repository.query.SortPolicy;
import com.documind.enterprise.repository.query.UtcTimeRange;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaginationSortingAndRangeTest {

    @Test
    void defaultsAreFirstPageSize20WithPolicyDefaultSortAndTieBreaker() {
        Pageable p = SafePageRequest.defaults(SortPolicy.DOCUMENT);
        assertThat(p.getPageNumber()).isZero();
        assertThat(p.getPageSize()).isEqualTo(20);
        assertThat(p.getSort().stream().map(Sort.Order::getProperty)).containsExactly("createdAt", "id");
        assertThat(p.getSort().getOrderFor("createdAt").getDirection()).isEqualTo(Sort.Direction.DESC);
    }

    @Test
    void boundaryPageSizesAreAcceptedAndOutOfRangeRejected() {
        assertThat(SafePageRequest.of(SortPolicy.AUDIT_LOG, 0, 1, null, null).getPageSize()).isEqualTo(1);
        assertThat(SafePageRequest.of(SortPolicy.AUDIT_LOG, 0, 100, null, null).getPageSize()).isEqualTo(100);
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.AUDIT_LOG, 0, 0, null, null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.AUDIT_LOG, 0, 101, null, null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.AUDIT_LOG, 0, -5, null, null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void negativeAndExcessivePageIndexesAreRejected() {
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.DOCUMENT, -1, 20, null, null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(SafePageRequest.of(SortPolicy.DOCUMENT, SafePageRequest.MAX_PAGE_INDEX, 20, null, null)
                .getPageNumber()).isEqualTo(10_000);
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.DOCUMENT, SafePageRequest.MAX_PAGE_INDEX + 1, 20,
                null, null)).isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"passwordHash", "ocrData.extractedText", "storageRef", "fileHash", "$where",
            "createdAt; drop", "", "CREATEDAT"})
    void sortFieldsOutsideTheAllowlistAreRejectedForDocuments(String field) {
        assertThatThrownBy(() -> SafePageRequest.of(SortPolicy.DOCUMENT, 0, 20, field, null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void everyAllowlistedDocumentFieldIsAcceptedWithStableSecondaryKey() {
        for (String field : SortPolicy.DOCUMENT.allowedFields()) {
            Pageable p = SafePageRequest.of(SortPolicy.DOCUMENT, 0, 20, field, Sort.Direction.ASC);
            assertThat(p.getSort().stream().map(Sort.Order::getProperty)).containsExactly(field, "id");
        }
        assertThat(SortPolicy.DOCUMENT.allowedFields())
                .containsExactlyInAnyOrder("documentCode", "createdAt", "updatedAt", "status", "originalFilename");
    }

    @Test
    void allowlistsNeverContainSensitiveOrStoragePaths() {
        for (SortPolicy policy : new SortPolicy[]{SortPolicy.DOCUMENT, SortPolicy.WORKFLOW_LOG,
                SortPolicy.AUDIT_LOG, SortPolicy.USER}) {
            assertThat(policy.allowedFields()).doesNotContain("passwordHash", "storageRef", "fileHash",
                    "email", "safeMetadata", "extractedText");
        }
        assertThat(SortPolicy.WORKFLOW_LOG.allowedFields()).containsExactlyInAnyOrder("createdAt", "updatedAt", "status");
        assertThat(SortPolicy.AUDIT_LOG.allowedFields()).containsExactlyInAnyOrder("timestamp", "eventId");
    }

    @Test
    void timeRangeIsStartInclusiveEndExclusiveAndValidated() {
        Instant a = Instant.parse("2026-01-01T00:00:00Z");
        Instant b = Instant.parse("2026-02-01T00:00:00Z");
        UtcTimeRange r = new UtcTimeRange(a, b);
        assertThat(r.fromInclusive()).isEqualTo(a);
        assertThat(r.toExclusive()).isEqualTo(b);
        assertThatThrownBy(() -> new UtcTimeRange(b, a)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new UtcTimeRange(a, a)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new UtcTimeRange(null, b)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new UtcTimeRange(a, a.plusSeconds(367L * 86400)))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
