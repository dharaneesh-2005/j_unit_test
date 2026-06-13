import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

public class TextProcessorTest {

    private final TextProcessor processor = new TextProcessor();

    @Test
    public void testHappyPath() {
        // Test a normal standard input string
        String input = "Java OOPs Java";
        Map<String, Integer> result = processor.tokenizeAndCount(input);

        // Verify counts are accurate
        assertEquals(2, result.get("java"));
        assertEquals(1, result.get("oops"));
    }


    @Test
    public void testEmptyAndWhitespaceInput() {
        // Edge Case: What if the file exists but has zero characters or just spaces?
        String emptyInput = "";
        String whitespaceInput = "    \n  \t ";

        Map<String, Integer> emptyResult = processor.tokenizeAndCount(emptyInput);
        Map<String, Integer> whitespaceResult = processor.tokenizeAndCount(whitespaceInput);

        // The map should be empty, NOT null, and shouldn't contain empty string keys
        assertTrue(emptyResult.isEmpty(), "Map should be empty for empty input");
        assertTrue(whitespaceResult.isEmpty(), "Map should be empty for spaces");
    }

    @Test
    public void testNullInput() {
        // Edge Case: What if the file reader fails and passes a null reference?
        Map<String, Integer> result = processor.tokenizeAndCount(null);

        assertNotNull(result, "Should never return null; return an empty map instead");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testPunctuationAndCaseInsensitivity() {
        // Edge Case: Making sure cleaning symbols doesn't corrupt token counts
        String messyInput = "Threading! THREADING, threading.";
        Map<String, Integer> result = processor.tokenizeAndCount(messyInput);

        assertEquals(1, result.size());
        assertEquals(3, result.get("threading"));
    }
}
