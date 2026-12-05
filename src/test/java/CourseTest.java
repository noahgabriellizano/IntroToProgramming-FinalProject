import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void testRegisterStudent() {
        Student input = new Student("Joe", Student.Gender.MALE, new Address(6, "a", "m", Address.Province.AB, "H9K1L7"), new Department("math"));
        Course course = new Course("programming", 6, new Department("math"));
        boolean expected = true;
        boolean result = course.registerStudent(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testAddAssignment() {
        Course course = new Course("programming", 6, new Department("math"));
        String stringInput = "Test 1";
        int intInput = 67;
        boolean expected = true;
        boolean result = course.addAssignment(stringInput, intInput);
        Assertions.assertEquals(expected, result);
    }
}
