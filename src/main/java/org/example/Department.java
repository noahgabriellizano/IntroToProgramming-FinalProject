package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
public class Department {
    private String departmentId;
    @Setter private String departmentName;
    private static int nextId = 1;

    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
        } else {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    /**
     * checks if department name is valid
     * @param departmentName the inputted name
     * @return true if valid or false if not
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        for (int i = 0; i < departmentName.length(); i++) {
            if (departmentName.charAt(i) != ' ' && !Character.isLetter(departmentName.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}
