import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void testRegisterCourse() {
        Student student = new Student("Joe", Student.Gender.MALE, new Address(6, "a", "m", Address.Province.AB, "H9K1L7"), new Department("math"));
        Course input = new Course("programming", 6, new Department("math"));
        boolean expected = true;
        boolean result = student.registerCourse(input);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse() {
        Student student = new Student("Joe", Student.Gender.MALE, new Address(6, "a", "m", Address.Province.AB, "H9K1L7"), new Department("math"));
        Course input = new Course("programming", 6, new Department("math"));
        boolean expected = false;
        boolean result = student.dropCourse(input);
        Assertions.assertEquals(expected, result);
    }
}
