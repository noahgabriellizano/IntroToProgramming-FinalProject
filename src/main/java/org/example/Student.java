package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE, NONBINARY
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * adds a course to the registered courses and the student to the courses list and puts null for all the course assignments
     * @param course inputted course
     * @return true if the student doesn't already have the course or else it is false
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);

        course.getRegisteredStudents().add(this);

        for (int i = 0; i < course.getAssignments().size(); i++) {
            course.getAssignments().get(i).getScores().add(null);
        }

        course.getFinalScores().add(null);

        return true;
    }

    /**
     * removes the course from the registered courses and the student from the course list
     * @param course inputted course
     * @return true if the student already have the course or else false
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);

        course.getRegisteredStudents().remove(this);

        return true;
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", department=" + department.getDepartmentName() +
                '}';
    }

    @Override
    public String toString() {
        String courses = "";

        for (Course course : registeredCourses) {
            course.toSimplifiedString();
        }

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", department=" + department.getDepartmentName() +
                ", studentName='" + studentName + '\'' +
                ", registeredCourses='" + courses + '\'' +
                '}';
    }
}
