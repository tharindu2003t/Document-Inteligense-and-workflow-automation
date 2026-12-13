package com.documind;

import com.documind.document.*;
import com.documind.common.DepartmentCatalog;
import org.junit.jupiter.api.Test;
import com.documind.intake.SmileClassifierService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/** Check the exact boundary without starting Spring or MongoDB. */
@ExtendWith(MockitoExtension.class)
class SmileClassifierUnitTest {
    /** Check the raw probability before converting it to a percentage for the API. */
    @ParameterizedTest
    @CsvSource({"0.74999,false", "0.75,true", "0.75001,true"})
    void threshold(double score, boolean green) {
        // 1. Exactly 75 percent must pass.
        assertThat(SmileClassifierService.confident(score)).isEqualTo(green);
    }

    /** Check that every trained label can win in its own department. */
    @Test
    void allLabels() throws Exception {
        // 1. Keep field extraction separate from the real Smile prediction.
        ObjectMapper mapper = mock(ObjectMapper.class);
        var classifier = new SmileClassifierService(mapper);
        int checked = 0;
        for (var dept : DepartmentCatalog.ALL) {
            for (var lesson : dept.lessons()) {
                // 2. Give the classifier the category title a sender might use.
                var doc = new DocumentRecord();
                doc.setDepartmentCode(dept.code());
                doc.setExtractedText(lesson.category());
                classifier.classify(doc);
                assertThat(doc.getCategoryName()).as(lesson.category()).isEqualTo(lesson.category());
                assertThat(doc.getSign()).isEqualTo(ClassificationSign.GREEN);
                assertThat(doc.getConfidence()).isBetween(75.0, 100.0);
                checked++;
            }
        }
        // 3. General must never be a trained label.
        assertThat(checked).isEqualTo(22);
        verify(mapper, times(22)).writeValueAsString(anyMap());
    }
}
