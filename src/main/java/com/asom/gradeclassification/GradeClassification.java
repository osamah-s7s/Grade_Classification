/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.asom.gradeclassification;

import java.util.*;
/**
 *
 * @author Eng. Oshu
 */

public class GradeClassification {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the average mark
        System.out.print("Enter the average mark: ");
        double averageMark = scanner.nextDouble();

        // Close the scanner to prevent resource leak
        scanner.close();

        // Determine the honours classification based on the average mark
        String classification;
        if (averageMark >= 70) {
            classification = "A - First Class";
        } else if (averageMark >= 60) {
            classification = "B - Second Class (Upper Division)";
        } else if (averageMark >= 50) {
            classification = "C - Second Class (Lower Division)";
        } else if (averageMark >= 40) {
            classification = "D - Third Class";
        } else {
            classification = "F - Failed";
        }

        // Display the honours classification
        System.out.println("Honours classification: " + classification);
    }
}
