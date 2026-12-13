package com.documind.intake;

import java.io.*;
import java.nio.charset.StandardCharsets;
import javax.imageio.ImageIO;
import net.sourceforge.tess4j.Tesseract;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.extractor.XSSFExcelExtractor;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

/** Turn different file formats into plain text so one classifier can read them all. */
@Service
@Slf4j
public class PureJavaOcrService {
    /** Read supported files and leave unreadable ones for manual review. */
    public String extract(String extension, byte[] bytes) {
        // 1. Choose the reader by extension and close every opened document.
        try (var input = new ByteArrayInputStream(bytes)) {
            switch (extension) {
                case "pdf":
                    try (var pdf = Loader.loadPDF(bytes)) {
                        return new PDFTextStripper().getText(pdf);
                    }
                case "docx":
                    try (var word = new XWPFDocument(input);
                         var reader = new XWPFWordExtractor(word)) {
                        return reader.getText();
                    }
                case "xlsx":
                    try (var book = new XSSFWorkbook(input);
                         var reader = new XSSFExcelExtractor(book)) {
                        return reader.getText();
                    }
                case "txt", "csv":
                    return new String(bytes, StandardCharsets.UTF_8);
                case "jpg", "jpeg", "png":
                    // 2. Load the native OCR library only when an image arrives.
                    var image = ImageIO.read(input);
                    if (image == null) return "";
                    Tesseract engine = new Tesseract();
                    String data = System.getenv("TESSDATA_PREFIX");
                    if (data != null) engine.setDatapath(data);
                    return engine.doOCR(image);
                default:
                    return "";
            }
        } catch (Exception | LinkageError failure) {
            // 3. Missing native libraries or broken files should not stop intake.
            log.warn("Text unavailable for {} ({})", extension, failure.getClass().getSimpleName());
            return "";
        }
    }
}
