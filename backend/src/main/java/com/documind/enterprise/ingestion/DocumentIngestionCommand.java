package com.documind.enterprise.ingestion;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.IntakeChannel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

/**
 * Shared ingestion command passed by Web Portal, Webhook, Shared Folder Watcher, and IMAP Watcher.
 */
public record DocumentIngestionCommand(
        @NotEmpty byte[] content,
        @NotBlank String filename,
        @NotBlank String contentType,
        @NotNull IntakeChannel channel,
        Department targetDepartment,
        @NotBlank String actorId
) {
}
