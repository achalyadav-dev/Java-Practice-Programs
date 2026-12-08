
package com.newproject;

import java.util.Scanner;

public class Interest {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Accept age from the user
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Accept gender from the user
        System.out.print("Enter your gender (M/F): ");
        char gender = sc.next().charAt(0);

        // Check whether age is below 60
        if (age < 60) {
            System.out.println("Rate of Interest = 5%");
        }

        // Check gender if age is 60 or above
        else {

            // Check for male
            if (gender == 'M' || gender == 'm') {
                System.out.println("Rate of Interest = 9%");
            }

            // Check for female
            else if (gender == 'F' || gender == 'f') {
                System.out.println("Rate of Interest = 9.5%");
            }

            // Handle invalid gender
            else {
                System.out.println("Invalid Gender");
            }
        }

        // Close Scanner
        sc.close();
    }
}

