
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NLPProcessor {

    public String normalizeText(String input) {

        if (input == null) {
            return "";
        }

        return input.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    public List<String> tokenize(String input) {

        String normalized = normalizeText(input);

        List<String> tokens = new ArrayList<>();

        if (normalized.isEmpty()) {
            return tokens;
        }

        String[] words = normalized.split("\\s+");

        List<String> stopWords = Arrays.asList(
                "is", "am", "are", "the", "a", "an",
                "what", "how", "when", "where",
                "do", "does", "can", "could",
                "please", "tell", "me", "about",
                "i", "you", "your", "my", "to",
                "of", "and", "in", "for", "it"
        );

        for (String word : words) {

            if (!stopWords.contains(word)) {
                tokens.add(word);
            }
        }

        return tokens;
    }
}
