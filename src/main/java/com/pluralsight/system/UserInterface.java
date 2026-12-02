package com.pluralsight.system;

import com.pluralsight.entrees.Taco;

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
                    *  [2] Add Burrito                                      *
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
                case 1 -> addTaco(order);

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

    public void addTaco(Order order) {

        System.out.println("""
                *********************************************************
                *                     TACO SELECTION                    *
                *********************************************************
                *                                                       *
                *  [1] Single Taco                              $3.50   *
                *  [3] Three-Taco Plate                         $5.00   *
                *                                                       *
                *********************************************************
                *  [0] Return to Order Menu                             *
                *********************************************************
                """);
        int quantity = Console.promptForInt("Select how many you would like: ");

        //making sure only valid options are 1 3 0
        while (quantity != 1 && quantity != 3 && quantity != 0) {
            System.out.println("Error. please select from the numbers above");
            quantity = Console.promptForInt("Select how many you would like: ");
        }
        if (quantity == 0) {
            return;
        }
        System.out.println("""
                *********************************************************
                *                    SHELL SELECTION                    *
                *********************************************************
                *                                                       *
                *  [1] Corn                                             *
                *  [2] Flour                                            *
                *  [3] Hard Shell                                       *
                *  [4] Bowl                                             *
                *                                                       *
                *********************************************************
                *  [0] Cancel Taco                                      *
                *********************************************************
                """);
        int shellChoice = Console.promptForInt("What kind of shell would you like: ");

        //making only valid prompts 0-4
        while (shellChoice < 0 || shellChoice > 4) {
            System.out.println("Error, select from the above choices");
            shellChoice = Console.promptForInt("What kind of shell would you like: ");

        }
        //allows order to be canceled
        if (shellChoice == 0) {
            return;
        }

        //switch to assign taco shell
        String shell = switch (shellChoice) {
            case 1 -> "Corn";
            case 2 -> "Flour";
            case 3 -> "Hard Shell";
            case 4 -> "Bowl";
            default -> throw new IllegalArgumentException("Invalid shell selection");
        };
        //asking to add regular topping of salsa
        String salsaChoice = Console.promptForString("Would you like to add salsa? (Yes/No): ");

        while (!salsaChoice.equalsIgnoreCase("yes") && !salsaChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            salsaChoice = Console.promptForString("Would you like salsa? (Yes/No): ");
        }

        boolean salsa = salsaChoice.equalsIgnoreCase("yes");


        //asking to add regular topping of salsa

        String quesoChoice = Console.promptForString("would you like to add queso: ");

        while (!quesoChoice.equalsIgnoreCase("yes") && !quesoChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            quesoChoice = Console.promptForString("Would you like salsa? (Yes/No): ");

        }
        boolean queso = quesoChoice.equalsIgnoreCase("yes");

        Taco taco = new Taco(shell,salsa,queso,quantity);
        System.out.println(taco);
    }
}
