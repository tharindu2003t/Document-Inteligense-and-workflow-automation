package com.documind.enterprise;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(GlobalExceptionHandlerTest.TestControllerConfig.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @TestConfiguration
    static class TestControllerConfig {
        @RestController
        @RequestMapping("/api/v1/test-errors")
        static class TestErrorController {
            record SamplePayload(@NotBlank(message = "title is required") String title) {}

            @PostMapping("/validate")
            public String validate(@Valid @RequestBody SamplePayload payload) {
                return payload.title();
            }

            @GetMapping("/boom")
            public String boom() {
                throw new RuntimeException("sensitive-db-secret-do-not-leak");
            }
        }
    }

    @Test
    @WithMockUser
    void validationFailureReturns400WithFieldErrors() throws Exception {
        mockMvc.perform(post("/api/v1/test-errors/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.validationErrors.title").value("title is required"));
    }

    @Test
    @WithMockUser
    void malformedJsonReturns400() throws Exception {
        mockMvc.perform(post("/api/v1/test-errors/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{bad-json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("MALFORMED_JSON"));
    }

    @Test
    @WithMockUser
    void unsupportedMediaTypeReturns415() throws Exception {
        mockMvc.perform(post("/api/v1/test-errors/validate")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("plain text"))
                .andExpect(status().isUnsupportedMediaType())
                .andExpect(jsonPath("$.errorCode").value("UNSUPPORTED_MEDIA_TYPE"));
    }

    @Test
    @WithMockUser
    void internalErrorHidesSensitiveDetailsAndStackTraces() throws Exception {
        mockMvc.perform(get("/api/v1/test-errors/boom"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.errorCode").value("INTERNAL_ERROR"))
                .andExpect(jsonPath("$.message").value("An unexpected internal error occurred"))
                .andExpect(content().string(not(containsString("sensitive-db-secret-do-not-leak"))))
                .andExpect(content().string(not(containsString("RuntimeException"))));
    }
}
