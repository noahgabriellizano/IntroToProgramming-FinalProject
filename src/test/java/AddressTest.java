import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void testIsValidPostalCode() {
        String inputtedCode = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(inputtedCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsValidPostalCodeTooLong() {
        String inputtedCode = "A1B2C3D4";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(inputtedCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsValidPostalCodeWrongChars() {
        String inputtedCode = "AAA333";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(inputtedCode);
        Assertions.assertEquals(expected, result);
    }
}
