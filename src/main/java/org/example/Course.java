package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * adds a student to registered students then adds a null score to final scores and for each assignment
     * @param student the inputted student
     * @return true if registered students doesnt contain student false otherwise
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        student.getRegisteredCourses().add(this);

        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * calculates the weighted average score for a student
     * @return the weightred average score
     */
    public int[] calcStudentsAverage() {
        int[] weightedScores = new int[registeredStudents.size()];

        for (int i = 0; i < assignments.size(); i++) {
            for (int j = 0; j < assignments.get(i).getScores().size(); j++) {
                weightedScores[j] += (int) Math.round(assignments.get(i).getScores().get(j) * assignments.get(i).getWeight() / 100);
            }
        }

        return weightedScores;
    }

    /**
     * adds an assignment to the assignments array list
     * @param assignmentName inputted assignment name
     * @param weight inputted wiehgt
     * @return true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * generates scores for all the assignments and final grades
     */
    public void generateScores() {
        for (int i = 0; i < assignments.size(); i++) {
            assignments.get(i).generateRandomScore();
        }

        int[] weightedScores = calcStudentsAverage();

        for(int i = 0; i < finalScores.size(); i++) {
            finalScores.set(i, weightedScores[i]);
        }
    }

    /**
     * displays all the scores and averages in a table
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n\n", courseName, courseId);
        System.out.printf("%-20s", "Students \\ Assignments");

        for (int i = 0; i < assignments.size(); i++) {
            System.out.printf("%20s", assignments.get(i).getAssignmentName());
        }

        System.out.printf("%20s", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.println("\n");
            for (int j = 0; j < assignments.size() + 2; j++) {
                if (j == 0) {
                    System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
                } else if (j == assignments.size() + 1) {
                    System.out.printf("%20d", finalScores.get(i));
                } else {
                    System.out.printf("%20d", assignments.get(j - 1).getScores().get(i));
                }
            }
        }

        System.out.println("\n");
        System.out.printf("%-20s", "Average");

        for (int i = 0; i < assignments.size(); i++) {
            int average = 0;

            for (int score : assignments.get(i).getScores()) {
                average += score;
            }

            average /= assignments.get(i).getScores().size();

            System.out.printf("%20d", average);
        }

        int finalAverage = 0;

        for (int finalScore : finalScores) {
            finalAverage += finalScore;
        }

        System.out.printf("%20d\n", finalAverage / finalScores.size());
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName=" + department.getDepartmentName() +
                '}';
    }

    @Override
    public String toString() {
        String students = "";

        for (Student student : registeredStudents) {
            student.toSimplifiedString();
        }

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department +
                ", assignments=" + assignments +
                ", registeredStudents=" + students +
                ", finalScores=" + finalScores +
                '}';
    }


    /**
     * checks if the assignment weight is 100
     * @return true if total assignment weight is 100 else false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return sum == 100;
    }
}
