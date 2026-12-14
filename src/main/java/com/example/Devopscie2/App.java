
package com.example.Devopscie2;

public class App {

    public static int calculateTotal(int[] marks) {
        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException("Enter exactly 5 marks");
        }

        int total = 0;

        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                    "Marks must be between 0 and 100"
                );
            }
            total += mark;
        }

        return total;
    }

    public static double calculatePercentage(int[] marks) {
        return calculateTotal(marks) / 5.0;
    }

    public static String calculateGrade(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid percentage");
        }

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else {
            return "D";
        }
    }

    // Intentional code-quality issues for SonarQube testing
    public void checkCodeSmell() {
        int number = 10;
        int unusedValue = 20;

        System.out.println("Testing SonarQube");
    }

    public static void main(String[] args) {

        int[] marks = {85, 90, 80, 75, 90};

        int total = calculateTotal(marks);
        double percentage = calculatePercentage(marks);
        String grade = calculateGrade(percentage);

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
    }
}
