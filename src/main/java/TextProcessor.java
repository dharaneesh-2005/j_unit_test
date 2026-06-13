import java.util.HashMap;
import java.util.Map;

public class TextProcessor {

    // This pure method can now be easily targeted by automated tests
    public Map<String, Integer> tokenizeAndCount(String fileContent) {
        Map<String, Integer> tokenCounts = new HashMap<>();

        // Defensive Programming: Handle null or empty inputs immediately
        if (fileContent == null || fileContent.trim().isEmpty()) {
            return tokenCounts; // Return a clean, empty map instead of crashing
        }

        // Clean and tokenize
        String cleanedText = fileContent.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", "");
        String[] tokens = cleanedText.split("\\s+");

        // Aggregate counts
        for (String token : tokens) {
            if (!token.isEmpty()) {
                tokenCounts.put(token, tokenCounts.getOrDefault(token, 0) + 1);
            }
        }
        return tokenCounts;
    }
}
