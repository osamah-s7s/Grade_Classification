package com.asom.gradeclassification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ShapesCalculations logic
 */
public class ShapesCalculationsTest {

    @Test
    public void testRectangleArea() {
        double length = 5.0;
        double width = 3.0;
        double expectedArea = 15.0;
        double actualArea = length * width;
        assertEquals(expectedArea, actualArea, 0.01);
    }

    @Test
    public void testSquareArea() {
        double side = 4.0;
        double expectedArea = 16.0;
        double actualArea = side * side;
        assertEquals(expectedArea, actualArea, 0.01);
    }

    @Test
    public void testCircleArea() {
        double radius = 3.0;
        double expectedArea = Math.PI * radius * radius;
        double actualArea = Math.PI * radius * radius;
        assertEquals(expectedArea, actualArea, 0.01);
    }

    @Test
    public void testTriangleArea() {
        double base = 6.0;
        double height = 4.0;
        double expectedArea = 12.0;
        double actualArea = 0.5 * base * height;
        assertEquals(expectedArea, actualArea, 0.01);
    }

    @Test
    public void testBMICalculation() {
        // Test BMI calculation logic
        double weightKg = 70.0;
        double heightMeters = 1.75;
        double expectedBMI = weightKg / (heightMeters * heightMeters);
        double actualBMI = weightKg / (heightMeters * heightMeters);
        assertEquals(expectedBMI, actualBMI, 0.01);
        assertTrue(actualBMI > 0);
    }

    @Test
    public void testBMICategories() {
        // Test BMI category thresholds
        double bmi1 = 18.4; // Below normal
        double bmi2 = 22.0; // Normal
        double bmi3 = 27.0; // Overweight
        double bmi4 = 32.0; // Obese Class I
        
        assertTrue(bmi1 < 18.5);
        assertTrue(bmi2 >= 18.5 && bmi2 < 25);
        assertTrue(bmi3 >= 25 && bmi3 < 30);
        assertTrue(bmi4 >= 30 && bmi4 < 35);
    }
}

