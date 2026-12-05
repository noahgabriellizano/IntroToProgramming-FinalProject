import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testDepartmentName() {
        String inputtedName = "intro to programming";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(inputtedName);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDepartmentNameDigit() {
        String inputtedName = "intro to programming2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(inputtedName);
        Assertions.assertEquals(expected, result);
    }
}
