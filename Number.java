

package com.newproject;

import java.util.Scanner;

public class Number{
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Accept number from the user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check whether the number is positive
        if (num > 0) {
            System.out.println("Number is Positive");
        }

        // Check whether the number is negative
        else if (num < 0) {
            System.out.println("Number is Negative");
        }

        // If neither positive nor negative, it is zero
        else {
            System.out.println("Number is Neutral");
        }

        // Close Scanner
        sc.close();
    }
}

