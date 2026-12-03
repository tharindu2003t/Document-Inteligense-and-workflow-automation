package com.documind.enterprise;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class DocuMindApplicationTests {

    @Test
    void contextLoadsWithoutDatabase() {
        // Verifies Spring Boot 3.3 context starts cleanly on Java 21 without MongoDB Atlas credentials.
    }
}
