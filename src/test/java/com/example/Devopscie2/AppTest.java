
package com.example.Devopscie2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testCalculateTotal() {
        int[] marks = {80, 75, 90, 85, 70};

        // Intentionally wrong expected value
        assertEquals(500, App.calculateTotal(marks));
    }

    @Test
    void testZeroMarks() {
        int[] marks = {0, 0, 0, 0, 0};

        assertEquals(0, App.calculateTotal(marks));
    }

    @Test
    void testNullMarks() {
        assertThrows(
            IllegalArgumentException.class,
            () -> App.calculateTotal(null)
        );
    }

    @Test
    void testInvalidNumberOfMarks() {
        int[] marks = {80, 75, 90};

        assertThrows(
            IllegalArgumentException.class,
            () -> App.calculateTotal(marks)
        );
    }
}
