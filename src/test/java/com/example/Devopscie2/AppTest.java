
package com.example.Devopscie2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testCalculateTotal() {
        int[] marks = {85, 90, 80, 75, 90};
        assertEquals(420, App.calculateTotal(marks));
    }

    @Test
    public void testCalculatePercentage() {
        int[] marks = {85, 90, 80, 75, 90};
        assertEquals(84.0, App.calculatePercentage(marks));
    }

    @Test
    public void testGradeAPlus() {
        assertEquals("A+", App.calculateGrade(95));
    }

    @Test
    public void testGradeA() {
        assertEquals("A", App.calculateGrade(84));
    }

    @Test
    public void testGradeB() {
        assertEquals("B", App.calculateGrade(75));
    }

    @Test
    public void testGradeC() {
        assertEquals("C", App.calculateGrade(65));
    }

    @Test
    public void testGradeD() {
        assertEquals("D", App.calculateGrade(45));
    }

    @Test
    public void testInvalidMarks() {
        int[] marks = {85, 90, 80, 75, 110};

        assertThrows(IllegalArgumentException.class,
                () -> App.calculateTotal(marks));
    }

    @Test
    public void testInvalidPercentage() {
        assertThrows(IllegalArgumentException.class,
                () -> App.calculateGrade(110));
    }
}
