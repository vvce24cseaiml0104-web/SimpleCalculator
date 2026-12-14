
package com.example.Devopscie2;

public class App {

    public static int calculateTotal(int[] marks) {

        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException(
                "Enter exactly 5 marks"
            );
        }

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public static void main(String[] args) {

        int[] marks = {80, 75, 90, 85, 70};

        int total = calculateTotal(marks);

        // Intentional code smell for SonarQube
        int unusedValue = 100;

        System.out.println("Total Marks: " + total);
    }
}
