package com.documind;

import com.documind.document.*;
import com.documind.intake.PureJavaOcrService;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Check real uploads against MongoDB so the guard, model and API are tested together. */
@SpringBootTest(properties = "documind.security.enabled=true")
@ActiveProfiles("dev")
@AutoConfigureMockMvc
@org.springframework.security.test.context.support.WithMockUser(roles = "DEPT_OFFICER")
@Transactional
class StepTwoTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;
    @Autowired DocumentRepository documents;
    @Autowired PureJavaOcrService reader;

    /** Check each document reader with real file bytes created in memory. */
    @Test
    void readPdfWordAndExcel() throws Exception {
        // 1. Write a PDF containing selectable text.
        var bytes = new ByteArrayOutputStream();
        try (var pdf = new PDDocument()) {
            PDPage page = new PDPage();
            pdf.addPage(page);
            try (var content = new PDPageContentStream(pdf, page)) {
                content.beginText();
                content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 12);
                content.newLineAtOffset(60, 600);
                content.showText("Supplier Invoice");
                content.endText();
            }
            pdf.save(bytes);
        }
        assertThat(reader.extract("pdf", bytes.toByteArray())).contains("Supplier Invoice");
        // 2. Check that Word paragraphs survive extraction.
        bytes.reset();
        try (var word = new XWPFDocument()) {
            word.createParagraph().createRun().setText("Contract terms");
            word.write(bytes);
        }
        assertThat(reader.extract("docx", bytes.toByteArray())).contains("Contract terms");
        // 3. Read a spreadsheet cell using the Excel reader.
        bytes.reset();
        try (var book = new XSSFWorkbook()) {
            book.createSheet().createRow(0).createCell(0).setCellValue("Purchase order");
            book.write(bytes);
        }
        assertThat(reader.extract("xlsx", bytes.toByteArray())).contains("Purchase order");
    }

    /** Send a real multipart request and find its saved row. */
    private DocumentRecord upload(String name, String text) throws Exception {
        // 1. Send the file with the test officer signed in.
        var file = new MockMultipartFile("file", name, "text/plain", text.getBytes(StandardCharsets.UTF_8));
        var result = mvc.perform(multipart("/api/intake/upload").file(file).param("departmentCode","FINANCE")
                .param("senderEmail","demo@company.example").param("subject","Example"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.trackingId").isString()).andReturn();
        // 2. Check the saved record instead of relying only on the response.
        return documents.findById(mapper.readTree(result.getResponse().getContentAsString()).get("id").asText())
                .orElseThrow();
    }

    /** Strong evidence should place an invoice in the finance category. */
    @Test
    void invoice() throws Exception {
        // 1. Submit a supplier invoice and check the score and fields.
        String text = "Supplier Invoice Number: INV-42 Total Amount: 100.00 Due Date: 2026-12-20";
        var doc = upload("invoice.txt", text);
        assertThat(doc.getSign()).isEqualTo(ClassificationSign.GREEN);
        assertThat(doc.getConfidence()).isBetween(75.0, 100.0);
        assertThat(doc.getCategoryName()).isEqualTo("Supplier Invoices");
        assertThat(doc.getExtractedFieldsJson()).contains("INV-42", "100.00", "2026-12-20");
        // 2. Compare the download with the original.
        mvc.perform(get("/api/documents/{id}/attachment", doc.getId())).andExpect(status().isOk())
                .andExpect(content().bytes(text.getBytes(StandardCharsets.UTF_8)));
    }

    /** Unfamiliar text needs a person to choose a category. */
    @Test
    void uncertain() throws Exception {
        // 1. Check the fallback rule.
        var doc = upload("garden.txt", "Flowers bloom in spring");
        assertThat(doc.getSign()).isEqualTo(ClassificationSign.AMBER);
        assertThat(doc.getConfidence()).isLessThan(75);
        assertThat(doc.getCategoryName()).isEqualTo("General");
        // 2. Require remarks and allow a valid correction.
        String url = "/api/documents/" + doc.getId() + "/review";
        mvc.perform(patch(url).contentType("application/json").content("{\"status\":\"APPROVED\"}"))
                .andExpect(status().isBadRequest());
        mvc.perform(patch(url).contentType("application/json").content("""
                {"categoryName":"Supplier Invoices","remarks":"Checked original","status":"APPROVED",
                 "extractedFields":{"referenceCode":"REF7"}}
                """)).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("APPROVED"))
                .andExpect(jsonPath("$.categoryName").value("Supplier Invoices"));
        assertThat(documents.findById(doc.getId()).orElseThrow().getExtractedFieldsJson()).contains("REF7", "Flowers");
    }

    /** Check that mailbox-specific labels survive the complete upload path. */
    @Test
    void financeBuckets() throws Exception {
        // 1. Exercise all four Finance labels, including the slash and spaces.
        for (String name : java.util.List.of("Supplier Invoices", "Utility Bills", "Payment Receipts", "Credit / Debit Notes")) {
            var result = upload("finance.txt", name);
            assertThat(result.getCategoryName()).isEqualTo(name);
            assertThat(result.getSign()).isEqualTo(ClassificationSign.GREEN);
        }
    }

    /** Dangerous extensions must win even when the contents look like an invoice. */
    @Test
    void quarantine() throws Exception {
        // 1. Verify that intake skipped extraction.
        var doc = upload("bill.exe", "Supplier invoice total");
        assertThat(doc.getSign()).isEqualTo(ClassificationSign.RED);
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.QUARANTINED);
        assertThat(doc.getExtractedText()).isNull();
        // 2. Check that the blocked original cannot be downloaded.
        mvc.perform(get("/api/documents/{id}/attachment", doc.getId())).andExpect(status().isForbidden());
    }
}
