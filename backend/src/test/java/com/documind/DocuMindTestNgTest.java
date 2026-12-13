package com.documind;

import com.documind.intake.AttachmentGuardService;
import com.documind.intake.TrackingNumbers;
import java.nio.charset.StandardCharsets;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/** Run fast format and file integrity checks with the TestNG provider. */
public class DocuMindTestNgTest {
    /** Confirm that visible references start at the agreed offset. */
    @Test
    public void trackingFormat() {
        // 1. Check the first two numbers and a larger sequence.
        assertEquals(TrackingNumbers.format(1), "DM-1001");
        assertEquals(TrackingNumbers.format(2), "DM-1002");
        assertEquals(TrackingNumbers.format(12000), "DM-13000");
    }

    /** Compare the production hash function with a known SHA-256 value. */
    @Test
    public void fingerprint() {
        // 1. Hash the same bytes twice and check the expected digest.
        byte[] bytes = "abc".getBytes(StandardCharsets.UTF_8);
        String digest = AttachmentGuardService.hash(bytes);
        assertEquals(digest, "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad");
        assertEquals(AttachmentGuardService.hash(bytes.clone()), digest);
        // 2. A changed byte must change the fingerprint.
        bytes[0]++;
        assertNotEquals(AttachmentGuardService.hash(bytes), digest);
    }
}
