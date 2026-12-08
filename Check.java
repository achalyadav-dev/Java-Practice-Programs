
package com.newproject;

import java.util.Scanner;

public class Check {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Accept number from the user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check whether the number is negative
        if (num < 0) {

            // Calculate square of negative number
            System.out.println("Square = " + (num * num));
        }

        // Check whether the number is even
        else if (num % 2 == 0) {

            // Calculate cube of even number
            System.out.println("Cube = " + (num * num * num));
        }

        // Display message for positive odd number
        else {
            System.out.println("Number is positive and odd");
        }

        // Close Scanner
        sc.close();
    }
}
