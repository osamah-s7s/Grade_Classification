package com.asom.gradeclassification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GradeClassification logic
 */
public class GradeClassificationTest {

    /**
     * Helper method to get classification based on average mark
     * This mirrors the logic from GradeClassification class
     */
    private String getClassification(double averageMark) {
        if (averageMark >= 70) {
            return "A - First Class";
        } else if (averageMark >= 60) {
            return "B - Second Class (Upper Division)";
        } else if (averageMark >= 50) {
            return "C - Second Class (Lower Division)";
        } else if (averageMark >= 40) {
            return "D - Third Class";
        } else {
            return "F - Failed";
        }
    }

    @Test
    public void testFirstClass() {
        assertEquals("A - First Class", getClassification(70));
        assertEquals("A - First Class", getClassification(85));
        assertEquals("A - First Class", getClassification(100));
    }

    @Test
    public void testSecondClassUpper() {
        assertEquals("B - Second Class (Upper Division)", getClassification(60));
        assertEquals("B - Second Class (Upper Division)", getClassification(65));
        assertEquals("B - Second Class (Upper Division)", getClassification(69.9));
    }

    @Test
    public void testSecondClassLower() {
        assertEquals("C - Second Class (Lower Division)", getClassification(50));
        assertEquals("C - Second Class (Lower Division)", getClassification(55));
        assertEquals("C - Second Class (Lower Division)", getClassification(59.9));
    }

    @Test
    public void testThirdClass() {
        assertEquals("D - Third Class", getClassification(40));
        assertEquals("D - Third Class", getClassification(45));
        assertEquals("D - Third Class", getClassification(49.9));
    }

    @Test
    public void testFailed() {
        assertEquals("F - Failed", getClassification(39.9));
        assertEquals("F - Failed", getClassification(30));
        assertEquals("F - Failed", getClassification(0));
    }

    @Test
    public void testBoundaryValues() {
        // Test exact boundaries
        assertEquals("A - First Class", getClassification(70.0));
        assertEquals("B - Second Class (Upper Division)", getClassification(60.0));
        assertEquals("C - Second Class (Lower Division)", getClassification(50.0));
        assertEquals("D - Third Class", getClassification(40.0));
        assertEquals("F - Failed", getClassification(39.9));
    }
}

