package com.documind.intake;

import com.documind.document.*;
import com.documind.common.DepartmentCatalog;
import com.documind.common.DepartmentCatalog.Lesson;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.*;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;
import smile.classification.DiscreteNaiveBayes;

/** Learn which words describe each department's work so uncertain files go to a person. */
@Service
public class SmileClassifierService {
    private static final double THRESHOLD = 0.75;
    private final ObjectMapper mapper;
    private final Map<String, Model> models = new HashMap<>();

    /** Each department compares only the categories that belong to its mailbox. */
    private record Model(List<Lesson> lessons, List<String> vocabulary, DiscreteNaiveBayes classifier) {}

    /** Train all 22 category labels once when the application starts. */
    public SmileClassifierService(ObjectMapper mapper) {
        // 1. Create one model per department so similar words cannot send files to another team.
        this.mapper = mapper;
        for (var department : DepartmentCatalog.ALL) {
            var lessons = department.lessons();
            var vocabulary = lessons.stream().flatMap(l -> Arrays.stream(l.words().split(" "))).distinct().toList();
            var classifier = new DiscreteNaiveBayes(DiscreteNaiveBayes.Model.MULTINOMIAL,
                    lessons.size(), vocabulary.size());
            // 2. Give every label the same number of examples.
            for (int i = 0; i < lessons.size(); i++) {
                String words = lessons.get(i).words();
                String[] tokens = words.split(" ");
                for (int j = 0; j < tokens.length; j++) {
                    // 3. Teach single words and pairs so "supplier quotations" is stronger than "supplier".
                    classifier.update(features(tokens[j], vocabulary), i);
                    String pair = tokens[j] + " " + tokens[(j + 1) % tokens.length];
                    classifier.update(features(pair, vocabulary), i);
                }
                classifier.update(features(words, vocabulary), i);
            }
            models.put(department.code(), new Model(lessons, vocabulary, classifier));
        }
    }

    /** Convert text to numbers without giving repeated words extra weight. */
    private int[] features(String text, List<String> vocabulary) {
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
        Model model = models.get(doc.getDepartmentCode());
        if (model == null) return;
        int[] input = features(text, model.vocabulary());
        if (Arrays.stream(input).sum() == 0) return;

        // 2. Compare only the winning score. Keep the API's 0 to 100 percentage.
        double[] scores = new double[model.lessons().size()];
        int winner = model.classifier().predict(input, scores);
        double probability = scores[winner];
        doc.setConfidence(probability * 100);
        // 3. Compare before rounding so 74.999 percent still needs review.
        if (confident(probability)) {
            doc.setCategoryName(model.lessons().get(winner).category());
            doc.setSign(ClassificationSign.GREEN);
        }
    }

    /** Use the same rule for every department, including an exact 75 percent match. */
    public static boolean confident(double probability) {
        // 1. Smile returns a probability between zero and one.
        return probability >= THRESHOLD;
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
