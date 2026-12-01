package com.pluralsight.system;

import com.pluralsight.Console;

public class UserInterface {

    public void homeScreen() {

        int choice;

        do {

            System.out.println("""
                    *********************************************************
                    *                        WELCOME                        *
                    *********************************************************
                    *                                                       *
                    *                  Let's Taco 'bout it                  *
                    *                                                       *
                    *********************************************************
                    *                                                       *
                    *  [1] New order                                        *
                    *  [2]                                                  *
                    *  [3]                                                  *
                    *  [4]                                                  *
                    *  [5]                                                  *
                    *                                                       *
                    *********************************************************
                    *                                                       *
                    *  [0] Exit Application                                 *
                    *                                                       *
                    *********************************************************
                    """);
            choice = Console.promptForInt("Please enter your selection: ");

            switch (choice) {
                case 1 -> orderScreen();

                case 0 -> System.out.println("Thank you! Have a nice day!");

                default -> System.out.println("Invalid selection. Please try again.");
            }
        } while (choice != 0);
    }

    public void orderScreen() {

        Order order = new Order();
        int choice;

        do {

            System.out.println("""
                    *********************************************************
                    *                       NEW ORDER                       *
                    *********************************************************
                    *                                                       *
                    *  [1] Add Taco                                         *
                    *  [2] Add Burrito                                       *
                    *  [3] Add Drink                                        *
                    *  [4] Add Chips & Salsa                                *
                    *  [5] View cart                                        *
                    *  [6] Remove Item                                      *
                    *  [7] Proceed To Checkout                              *
                    *                                                       *
                    *********************************************************
                    *                                                       *
                    *  [0] Cancel Entire Order                              *
                    *                                                       *
                    *********************************************************
                    """);
            choice = Console.promptForInt("Please enter your selection: ");

            switch (choice) {
                case 1 -> System.out.println("Adding taco...");

                case 2 -> System.out.println("Adding burrito...");

                case 3 -> System.out.println("Adding drink...");

                case 4 -> System.out.println("Adding chips and salsa...");

                case 5 -> System.out.println("Viewing cart...");

                case 6 -> System.out.println("Removing item...");

                case 7 -> System.out.println("Proceeding to checkout...");

                case 0 -> System.out.println("Order canceled.");

                default -> System.out.println("Invalid selection. Please try again.");
            }
        } while (choice !=0);
    }
}
