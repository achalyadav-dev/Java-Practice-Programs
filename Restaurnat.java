package com.newproject;

import java.util.Scanner;

public class Restaurnet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME TO YADAV DHABA");

        String answer;
        int grandTotal = 0;

        do {

            System.out.println("\n========== MENU ==========");

            System.out.println("\n----- STARTERS -----");
            System.out.println("1. Veg Manchurian       - Rs. 120");
            System.out.println("2. Paneer Tikka         - Rs. 150");
            System.out.println("3. French Fries         - Rs. 80");

            System.out.println("\n----- MAIN COURSE -----");
            System.out.println("4. Paneer Butter Masala - Rs. 180");
            System.out.println("5. Dal Tadka            - Rs. 120");
            System.out.println("6. Butter Roti          - Rs. 20");
            System.out.println("7. Veg Biryani          - Rs. 150");

            System.out.println("\n----- DESSERTS -----");
            System.out.println("8. Gulab Jamun          - Rs. 60");
            System.out.println("9. Ice Cream            - Rs. 50");
            System.out.println("10. Brownie             - Rs. 90");

            System.out.println("\nEnter your Choice:");
            int choice = sc.nextInt();

            int price = 0;

            switch (choice) {

                // STARTERS
                case 1:
                    price = 120;
                    break;

                case 2:
                    price = 150;
                    break;

                case 3:
                    price = 80;
                    break;

                // MAIN COURSE
                case 4:
                    price = 180;
                    break;

                case 5:
                    price = 120;
                    break;

                case 6:
                    price = 20;
                    break;

                case 7:
                    price = 150;
                    break;

                // DESSERTS
                case 8:
                    price = 60;
                    break;

                case 9:
                    price = 50;
                    break;

                case 10:
                    price = 90;
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }

            if (price > 0) {

                System.out.println("Enter the quantity:");
                int quantity = sc.nextInt();

                int total = price * quantity;

                grandTotal = grandTotal + total;

                System.out.println("Item Total: Rs. " + total);
            }

            System.out.println("\nDo you want anything else? (yes/no)");
            answer = sc.next();

        } while (answer.equalsIgnoreCase("yes"));

        System.out.println("\n======= FINAL BILL =======");
        System.out.println("Restaurant: YADAV DHABA");
        System.out.println("Grand Total: Rs. " + grandTotal);
        System.out.println("==========================");
        System.out.println("Thank you! Visit Again.");

        sc.close();
    }
}
