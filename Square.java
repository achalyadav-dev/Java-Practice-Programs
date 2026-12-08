
package com.newproject;

import java.util.Scanner;

public class Square {
    public static void main(String[] args) {

        // Create Scanner object to accept user input
        Scanner sc = new Scanner(System.in);

        // Accept a number from the user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check whether the number is even
        if (num % 2 == 0) {

            // Calculate and display the square
            int square = num * num;
            System.out.println("Square = " + square);

        } else {

            // Display message if the number is odd
            System.out.println("Number is odd");
        }

        // Close Scanner
        sc.close();
    }
}


