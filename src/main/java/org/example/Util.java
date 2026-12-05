package org.example;

import java.util.ArrayList;

public class Util {
    /**
     * modifies the original string to title case
     * @param str the inputted string
     * @return the inputted string in title case
     */
    public static String toTitleCase(String str) {
        ArrayList<Integer> spaceIndexes = new ArrayList<>();
        ArrayList<String> titleCaseWords = new ArrayList<>();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                spaceIndexes.add(i);
            }
        }

        if (spaceIndexes.isEmpty()) {
            return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }

        for (int i = 0; i <= spaceIndexes.size(); i++) {
            if (i == spaceIndexes.size()) {
                titleCaseWords.add(str.substring(spaceIndexes.get(i - 1) + 1));
            } else if (i == 0) {

                titleCaseWords.add(str.substring(0, spaceIndexes.get(i) + 1));
            } else {
                titleCaseWords.add(str.substring(spaceIndexes.get(i - 1) + 1, spaceIndexes.get(i) + 1));
            }
        }

        for (int i = 0; i < titleCaseWords.size(); i++) {
            titleCaseWords.set(i, titleCaseWords.get(i).substring(0, 1).toUpperCase() + titleCaseWords.get(i).substring(1).toLowerCase());
        }

        String titleCasedString = "";

        for (int i = 0; i < titleCaseWords.size(); i++) {
            titleCasedString += titleCaseWords.get(i);
        }

        return titleCasedString;
    }
}
