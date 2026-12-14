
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
    public void testInvalidMarks() {
        int[] marks = {85, 90, 80, 75, 110};

        assertThrows(IllegalArgumentException.class,
                () -> App.calculateTotal(marks));
    }
}
