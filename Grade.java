
package com.newproject;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        int total = 0;

        // Accept marks of five subjects
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            int marks = sc.nextInt();

            // Calculate total marks
            total = total + marks;
        }

        // Calculate percentage
        double percentage = total / 5.0;

        // Convert percentage into grade category
        int grade = (int) percentage / 10;

        // Display grade using switch case
        switch (grade) {

            case 10:
            case 9:
                System.out.println("Grade: A");
                break;

            case 8:
                System.out.println("Grade: B");
                break;

            case 7:
                System.out.println("Grade: C");
                break;

            case 6:
                System.out.println("Grade: D");
                break;

            case 5:
                System.out.println("Grade: E");
                break;

            default:
                System.out.println("Grade: F");
        }

        // Display total and percentage
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        // Close Scanner
        sc.close();
    }
}


