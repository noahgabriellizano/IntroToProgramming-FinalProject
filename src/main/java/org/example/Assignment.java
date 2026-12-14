package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@EqualsAndHashCode
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentName = Util.toTitleCase(assignmentName);
        this.weight = weight;
        this.assignmentId = String.format("S%03d", nextId++);
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the avg of all scores
     * @return the average of all scores
     */
    public double calcAssignmentAvg() {
        double sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return sum/scores.size();
    }

    /**
     * generates random score for every student based on the chosen bounds
     */
    public void generateRandomScore() {
        Random random = new Random();
        int randNum = random.nextInt(0, 11);
        int[] bounds = new int[2];

        switch (randNum) {
            case 0 -> {
                bounds[0] = 0;
                bounds[1] = 60;
            }

            case 1, 2 -> {
                bounds[0] = 60;
                bounds[1] = 70;
            }

            case 3, 4 -> {
                bounds[0] = 70;
                bounds[1] = 80;
            }

            case 5, 6, 7, 8 -> {
                bounds[0] = 80;
                bounds[1] = 90;
            }

            case 9, 10 -> {
                bounds[0] = 90;
                bounds[1] = 101;
            }

            default -> {
                bounds[0] = 0;
                bounds[1] = 0;
            }
        }

        for (int i = 0; i < scores.size(); i++) {
            scores.set(i, random.nextInt(bounds[0], bounds[1]));
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentID='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
