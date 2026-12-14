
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

    // Intentional code smell for SonarQube demonstration
    public static boolean isPositive(int number) {

        if (number > 0) {
            return true;
        }
        else if (number > 0) {
            return false;
        }

        return false;
    }

    public static void main(String[] args) {

        int[] marks = {80, 75, 90, 85, 70};

        int total = calculateTotal(marks);

        System.out.println("Total Marks: " + total);
        System.out.println("Is Positive: " + isPositive(10));
    }
}
