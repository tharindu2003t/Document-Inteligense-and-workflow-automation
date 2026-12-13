package com.documind.audit;

import com.documind.document.DocumentRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

/** Record changes using the verified login when one is available. */
@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository logs;

    /** Append an event without treating the document sender as the reviewer. */
    public void recordEvent(DocumentRecord doc, String action, String details) {
        // 1. Distinguish scheduled intake from anonymous local API calls.
        var auth = SecurityContextHolder.getContext().getAuthentication();
        String role = auth == null ? "SYSTEM" : "ANONYMOUS";
        String email = null;
        if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
            email = auth.getName();
            role = auth.getAuthorities().stream().map(a -> a.getAuthority().replaceFirst("^ROLE_", ""))
                    .findFirst().orElse("AUTHENTICATED");
        }
        // 2. Save a new row in the same transaction as the document.
        logs.insert(new AuditLog(doc.getTrackingId(), doc.getDepartmentCode(), email, role, action, details));
    }
}
