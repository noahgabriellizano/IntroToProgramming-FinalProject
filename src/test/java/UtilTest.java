import org.example.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void testToTitleCase() {
        String inputtedString = "computer science and math";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(inputtedString);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCaseOneWord() {
        String inputtedString = "computer";
        String expected = "Computer";
        String result = Util.toTitleCase(inputtedString);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCaseTwoWord() {
        String inputtedString = "computer science";
        String expected = "Computer Science";
        String result = Util.toTitleCase(inputtedString);
        Assertions.assertEquals(expected, result);
    }
}
