package com.documind.intake;

import com.documind.document.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.*;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;
import smile.classification.DiscreteNaiveBayes;

/** Learn which words describe each department's work so uncertain files go to a person. */
@Service
public class SmileClassifierService {
    /** Each lesson pairs a seeded category with example words. */
    private record Lesson(String department, String category, String words) {}
    private final List<Lesson> lessons = List.of(
            new Lesson("FINANCE", "Supplier Invoices", "invoice supplier payable subtotal vat total amount billing"),
            new Lesson("HR", "Personnel", "employee recruitment resume candidate salary personnel payroll leave"),
            new Lesson("OPERATIONS", "Reports", "operations report incident production shift maintenance output daily"),
            new Lesson("PROCUREMENT", "Purchase Orders", "purchase order quotation procurement vendor tender quantity requisition"),
            new Lesson("LEGAL", "Contracts", "contract agreement clause liability legal parties terms signature"),
            new Lesson("CUSTOMER_SERVICE", "Tickets", "ticket complaint customer support issue refund service helpdesk"));
    private final List<String> vocabulary = lessons.stream().flatMap(l -> Arrays.stream(l.words().split(" "))).toList();
    private final DiscreteNaiveBayes model = new DiscreteNaiveBayes(
            DiscreteNaiveBayes.Model.MULTINOMIAL, lessons.size(), vocabulary.size());
    private final ObjectMapper mapper;

    /** Train once at startup so uploads can share the same model. */
    public SmileClassifierService(ObjectMapper mapper) {
        // 1. Give each category an equal number of examples.
        this.mapper = mapper;
        for (int i = 0; i < lessons.size(); i++) {
            // 2. Teach each word alone and then in its category context.
            String words = lessons.get(i).words();
            for (String word : words.split(" ")) model.update(features(word), i);
            model.update(features(words), i);
        }
    }

    /** Convert text to numbers without giving repeated words extra weight. */
    private int[] features(String text) {
        // 1. Split words at spaces, numbers and punctuation.
        Set<String> words = new HashSet<>(Arrays.asList(text.toLowerCase(Locale.ROOT).split("[^a-z]+")));
        // 2. Mark every known word that appears in the document.
        return vocabulary.stream().mapToInt(word -> words.contains(word) ? 1 : 0).toArray();
    }

    /** Use only the selected department's probability to avoid cross-department filing. */
    public void classify(DocumentRecord doc) throws JsonProcessingException {
        // 1. Start in General when the text is empty or the department is new.
        String text = doc.getExtractedText();
        doc.setCategoryName("General");
        doc.setSign(ClassificationSign.AMBER);
        doc.setConfidence(0);
        doc.setExtractedFieldsJson(fields(text));
        int[] input = features(text);
        if (Arrays.stream(input).sum() == 0) return;

        // 2. Ask Smile for the probability of every trained category.
        double[] scores = new double[lessons.size()];
        model.predict(input, scores);
        for (int i = 0; i < scores.length; i++) {
            Lesson lesson = lessons.get(i);
            if (!lesson.department().equals(doc.getDepartmentCode())) continue;
            // 3. Compare the unrounded percentage with the 75 percent rule.
            doc.setConfidence(scores[i] * 100);
            if (doc.getConfidence() >= 75.0) {
                doc.setCategoryName(lesson.category());
                doc.setSign(ClassificationSign.GREEN);
            }
        }
    }

    /** Read a labelled value without guessing missing data. */
    private String value(String text, String label, String format) {
        // 1. Find the first label and take only the matching value.
        var match = Pattern.compile("(?i)\\b(?:" + label + ")\\b\\h*[:#=-]?\\h*(" + format + ")").matcher(text);
        return match.find() ? match.group(1) : "";
    }

    /** Give the review screen editable fields and a short preview. */
    private String fields(String text) throws JsonProcessingException {
        // 1. Read common invoice labels, allowing spaces and punctuation.
        String code = "[\\w./-]+";
        Map<String,String> result = new LinkedHashMap<>();
        result.put("invoiceNumber", value(text, "invoice\\h*(?:number|no\\b[.]?)|invoice(?=\\h*#)", code));
        result.put("totalAmount", value(text, "(?:grand\\h+)?total(?:\\h*amount)?", "(?:[A-Z]{3}\\h*|[$€£])?[0-9][0-9,.]*"));
        result.put("dueDate", value(text, "due\\h*date", code));
        result.put("referenceCode", value(text, "reference(?:\\h*code)?|ref", code));
        // 2. Let Jackson escape any quotes in the text.
        result.put("summary", text.strip().replaceAll("\\s+", " ").transform(s -> s.substring(0, Math.min(200, s.length()))));
        return mapper.writeValueAsString(result);
    }
}
