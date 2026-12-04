package com.pluralsight.system;

import com.pluralsight.additionals.ChipsAndSalsa;
import com.pluralsight.entrees.Entree;
import com.pluralsight.entrees.Taco;
import com.pluralsight.toppings.PremiumToppings;
import com.pluralsight.toppings.RegularToppings;
import com.pluralsight.entrees.Burrito;
import com.pluralsight.additionals.Drink;

import java.math.BigDecimal;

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
                    *  [6] Proceed To Checkout                              *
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

                case 2 -> addBurrito(order);

                case 3 -> addDrink(order);

                case 4 -> addChipsAndSalsa(order);

                case 5 -> viewCart(order);

                case 6 -> {
                    if (checkout(order)) {
                        return;
                    }
                }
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

        //step one of builder choose a shell

        System.out.println("""
                *********************************************************
                *                    SHELL SELECTION                    *
                *********************************************************
                *                                                       *
                *  [1] Corn                                             *
                *  [2] Flour                                            *
                *  [3] Hard Shell                                       *
                *                                                       *
                *********************************************************
                *  [0] Cancel Taco                                      *
                *********************************************************
                """);
        int shellChoice = Console.promptForInt("What kind of shell would you like: ");

        //making only valid prompts 0-4
        while (shellChoice < 0 || shellChoice > 3) {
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
            default -> throw new IllegalArgumentException("Invalid shell selection");
        };

        Taco taco = new Taco(shell, false, false, quantity);

        //step two of builder choose a meat type

            System.out.println("""
                    *********************************************************
                    *                    MEAT SELECTION                     *
                    *********************************************************
                    *                                                       *
                    *  [1] pollo                                            *
                    *  [2] carnitas                                         *
                    *  [3] pescado                                          *
                    *  [4] Chorizo                                          *
                    *  [5] Al Pastor                                        *
                    *  [6] Carne Asada                                      *
                    *                                                       *
                    *********************************************************
            """);
           int meatChoice = Console.promptForInt("Select which meat you would like: ");

           while (meatChoice <1 || meatChoice > 6) {
               System.out.println("Error, select an option listed above");
               meatChoice = Console.promptForInt("Select which meat you would like: ");

        }

            String meat = switch (meatChoice) {
                case 1-> "Pollo";
                case 2-> "Carnitas";
                case 3-> "Pescado";
                case 4-> "Chorizo";
                case 5-> "Al Pastor";
                case 6-> "Carne Asada";
                default ->throw new IllegalArgumentException("Invalid meat selection");
            };
            //check for extra meat
               System.out.println("Would you like extra " + meat + "?");
               System.out.println("[1] Yes");
               System.out.println("[2] No");

               int extraMeatChoice = Console.promptForInt("Enter your choice: ");

               while (extraMeatChoice != 1 && extraMeatChoice != 2) {
                   System.out.println("Error, select an option listed above");
                   extraMeatChoice = Console.promptForInt("Enter your choice: ");
               }

               //makes the selection into a boolean
               boolean extraMeat = extraMeatChoice == 1;

               taco.addPremiumToppings(new PremiumToppings(meat, "meat", extraMeat));

        //step three of builder choose a cheese type

        System.out.println("""
                        *********************************************************
                        *                   CHEESE SELECTION                    *
                        *********************************************************
                        *                                                       *
                        *  [1] Queso Fresco                                     *
                        *  [2] Oaxaca                                           *
                        *  [3] Cotija                                           *
                        *  [4] Cheddar                                          *
                        *                                                       *
                        *********************************************************
                        *  [0] No Cheese                                        *
                        *********************************************************
                """);

        int cheeseChoice = Console.promptForInt("Select which cheese you would like: ");

        while (cheeseChoice <0 || cheeseChoice > 4) {
            System.out.println("Error, select an option listed above");
            cheeseChoice = Console.promptForInt("Select which cheese you would like: ");
        }

        String cheese = switch (cheeseChoice) {
            case 1-> "Queso Fresco";
            case 2-> "Oaxaca";
            case 3-> "Cotija";
            case 4-> "Cheddar";
            case 0-> "No Cheese";
            default -> throw new IllegalArgumentException("Invalid cheese selection");
        };

        if (cheeseChoice !=0) {
            //check for extra cheese
            System.out.println("Would you like extra " + cheese + "?");
            System.out.println("[1] Yes");
            System.out.println("[2] No");

            int extraCheeseChoice = Console.promptForInt("Enter your choice: ");

            while (extraCheeseChoice != 1 && extraCheeseChoice != 2) {
                System.out.println("Error, select an option listed above");
                extraCheeseChoice = Console.promptForInt("Enter your choice: ");
            }

            //makes the selection into a boolean
            boolean extraCheese = extraCheeseChoice == 1;

            taco.addPremiumToppings(new PremiumToppings(cheese, "cheese", extraCheese));

        }

//step four builder select regular toppings
int toppingChoice;

do {

    System.out.println("""
                    *********************************************************
                    *               REGULAR TOPPING SELECTION               *
                    *********************************************************
                    *                                                       *
                    *  [1] Lettuce                                          *
                    *  [2] Cilantro                                         *
                    *  [3] Onions                                           *
                    *  [4] Tomatoes                                         *
                    *  [5] Jalapenos                                        *
                    *  [6] Radishes                                         *
                    *  [7] Pico de Gallo                                    *
                    *  [8] Guacamole                                        *
                    *  [9] Corn                                             *
                    *                                                       *
                    *  All regular toppings are included!                   *
                    *********************************************************
                    *  [0] Finish Regular Topping Selection                 *
                    *********************************************************
                    """);
            toppingChoice = Console.promptForInt("Select what toppings you would like to add: ");

            switch (toppingChoice) {

                case 1 -> taco.addRegularTopping(new RegularToppings("Lettuce", BigDecimal.ZERO));
                case 2 -> taco.addRegularTopping(new RegularToppings("Cilantro", BigDecimal.ZERO));
                case 3 -> taco.addRegularTopping(new RegularToppings("Onions", BigDecimal.ZERO));
                case 4 -> taco.addRegularTopping(new RegularToppings("Tomatoes", BigDecimal.ZERO));
                case 5 -> taco.addRegularTopping(new RegularToppings("Jalapenos", BigDecimal.ZERO));
                case 6 -> taco.addRegularTopping(new RegularToppings("Radishes", BigDecimal.ZERO));
                case 7 -> taco.addRegularTopping(new RegularToppings("Pico de Gallo", BigDecimal.ZERO));
                case 8 -> taco.addRegularTopping(new RegularToppings("Guacamole", BigDecimal.ZERO));
                case 9 -> taco.addRegularTopping(new RegularToppings("Corn", BigDecimal.ZERO));
                case 0 -> System.out.println("Basic toppings finished");
                default -> System.out.println("Error, pick a choice listed above");
            }

        } while (toppingChoice !=0);





         //step four builder salsa

        //asking to add regular topping of salsa
        String salsaChoice = Console.promptForString("Would you like to add salsa? (Yes/No): ");

        while (!salsaChoice.equalsIgnoreCase("yes") && !salsaChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            salsaChoice = Console.promptForString("Would you like salsa? (Yes/No): ");
        }

        boolean salsa = salsaChoice.equalsIgnoreCase("yes");
        taco.setSalsa(salsa);

        //step five builder queso

        //asking to add regular topping of queso

        String quesoChoice = Console.promptForString("would you like to add queso: ");

        while (!quesoChoice.equalsIgnoreCase("yes") && !quesoChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            quesoChoice = Console.promptForString("Would you like queso? (Yes/No): ");

        }
        boolean queso = quesoChoice.equalsIgnoreCase("yes");
        taco.setQueso(queso);
        //summary of taco so far
        System.out.println("********** TACO SUMMARY **********");
        System.out.println("Quantity: " + taco.getQuantity());
        System.out.println("Shell: " + taco.getShell());

        System.out.println("Regular Toppings:");

        for (RegularToppings topping : taco.getRegularToppings()) {
            System.out.println("- " + topping.getName());
        }

        System.out.println("Premium Toppings: ");

        for (PremiumToppings topping : taco.getPremiumToppings()) {
            if(topping.isExtra()){
                System.out.println("- " + topping.getName() + " is extra");
            } else {
                System.out.println("- " + topping.getName());
            }
        }

        if (taco.isSalsa()) {
            System.out.println("Salsa: Yes");
        }
        if (taco.isQueso()) {
            System.out.println("Queso: Yes");
        }


        System.out.println("Price: $" + taco.getPrice());
        System.out.println("**********************************");
        //adds the order of taco into the system
        order.addEntree(taco);
        System.out.println("Success! Taco has been added to the cart.");
        System.out.println("**********************************");


    }

    public void addBurrito(Order order) {

        //step one of builder choose a shell

        System.out.println("""
                *********************************************************
                *                    SHELL SELECTION                    *
                *********************************************************
                *                                                       *
                *  [1] Corn                                             *
                *  [2] Flour                                            *
                *  [3] Bowl                                             *
                *                                                       *
                *********************************************************
                *  [0] Cancel Burrito                                   *
                *********************************************************
                """);
        int shellChoice = Console.promptForInt("What kind of shell would you like: ");

        //making only valid prompts 0-3
        while (shellChoice < 0 || shellChoice > 3) {
            System.out.println("Error, select from the above choices");
            shellChoice = Console.promptForInt("What kind of shell would you like: ");

        }
        //allows order to be canceled
        if (shellChoice == 0) {
            return;
        }

        //switch to assign burrito shell
        String shell = switch (shellChoice) {
            case 1 -> "Corn";
            case 2 -> "Flour";
            case 3 -> "Bowl";
            default -> throw new IllegalArgumentException("Invalid shell selection");
        };

        //makes a new burrito object with nno salsa or queso currenntly
        Burrito burrito = new Burrito(shell, false,false);

        //step two of builder choose a meat type

        System.out.println("""
                    *********************************************************
                    *                    MEAT SELECTION                     *
                    *********************************************************
                    *                                                       *
                    *  [1] pollo                                            *
                    *  [2] carnitas                                         *
                    *  [3] pescado                                          *
                    *  [4] Chorizo                                          *
                    *  [5] Al Pastor                                        *
                    *  [6] Carne Asada                                      *
                    *                                                       *
                    *********************************************************
            """);
        int meatChoice = Console.promptForInt("Select which meat you would like: ");

        while (meatChoice <1 || meatChoice > 6) {
            System.out.println("Error, select an option listed above");
            meatChoice = Console.promptForInt("Select which meat you would like: ");

        }

        String meat = switch (meatChoice) {
            case 1-> "Pollo";
            case 2-> "Carnitas";
            case 3-> "Pescado";
            case 4-> "Chorizo";
            case 5-> "Al Pastor";
            case 6-> "Carne Asada";
            default ->throw new IllegalArgumentException("Invalid meat selection");
        };
        //check for extra meat
        System.out.println("Would you like extra " + meat + "?");
        System.out.println("[1] Yes");
        System.out.println("[2] No");

        int extraMeatChoice = Console.promptForInt("Enter your choice: ");

        while (extraMeatChoice != 1 && extraMeatChoice != 2) {
            System.out.println("Error, select an option listed above");
            extraMeatChoice = Console.promptForInt("Enter your choice: ");
        }

        //makes the selection into a boolean
        boolean extraMeat = extraMeatChoice == 1;

        burrito.addPremiumToppings(new PremiumToppings(meat, "meat", extraMeat));

        //step three of builder choose a cheese type

        System.out.println("""
                        *********************************************************
                        *                   CHEESE SELECTION                    *
                        *********************************************************
                        *                                                       *
                        *  [1] Queso Fresco                                     *
                        *  [2] Oaxaca                                           *
                        *  [3] Cotija                                           *
                        *  [4] Cheddar                                          *
                        *                                                       *
                        *********************************************************
                        *  [0] No Cheese                                        *
                        *********************************************************
                """);

        int cheeseChoice = Console.promptForInt("Select which cheese you would like: ");

        while (cheeseChoice <0 || cheeseChoice > 4) {
            System.out.println("Error, select an option listed above");
            cheeseChoice = Console.promptForInt("Select which cheese you would like: ");
        }

        String cheese = switch (cheeseChoice) {
            case 1-> "Queso Fresco";
            case 2-> "Oaxaca";
            case 3-> "Cotija";
            case 4-> "Cheddar";
            case 0-> "No Cheese";
            default -> throw new IllegalArgumentException("Invalid cheese selection");
        };

        if (cheeseChoice !=0) {
            //check for extra cheese
            System.out.println("Would you like extra " + cheese + "?");
            System.out.println("[1] Yes");
            System.out.println("[2] No");

            int extraCheeseChoice = Console.promptForInt("Enter your choice: ");

            while (extraCheeseChoice != 1 && extraCheeseChoice != 2) {
                System.out.println("Error, select an option listed above");
                extraCheeseChoice = Console.promptForInt("Enter your choice: ");
            }

            //makes the selection into a boolean
            boolean extraCheese = extraCheeseChoice == 1;

            burrito.addPremiumToppings(new PremiumToppings(cheese, "cheese", extraCheese));

        }

//step four builder select regular toppings
        int toppingChoice;

        do {

            System.out.println("""
                    *********************************************************
                    *               REGULAR TOPPING SELECTION               *
                    *********************************************************
                    *                                                       *
                    *  [1] Lettuce                                          *
                    *  [2] Cilantro                                         *
                    *  [3] Onions                                           *
                    *  [4] Tomatoes                                         *
                    *  [5] Jalapenos                                        *
                    *  [6] Radishes                                         *
                    *  [7] Pico de Gallo                                    *
                    *  [8] Guacamole                                        *
                    *  [9] Corn                                             *
                    *                                                       *
                    *  All regular toppings are included!                   *
                    *********************************************************
                    *  [0] Finish Regular Topping Selection                 *
                    *********************************************************
                    """);
            toppingChoice = Console.promptForInt("Select what toppings you would like to add: ");

            switch (toppingChoice) {

                case 1 -> burrito.addRegularTopping(new RegularToppings("Lettuce", BigDecimal.ZERO));
                case 2 -> burrito.addRegularTopping(new RegularToppings("Cilantro", BigDecimal.ZERO));
                case 3 -> burrito.addRegularTopping(new RegularToppings("Onions", BigDecimal.ZERO));
                case 4 -> burrito.addRegularTopping(new RegularToppings("Tomatoes", BigDecimal.ZERO));
                case 5 -> burrito.addRegularTopping(new RegularToppings("Jalapenos", BigDecimal.ZERO));
                case 6 -> burrito.addRegularTopping(new RegularToppings("Radishes", BigDecimal.ZERO));
                case 7 -> burrito.addRegularTopping(new RegularToppings("Pico de Gallo", BigDecimal.ZERO));
                case 8 -> burrito.addRegularTopping(new RegularToppings("Guacamole", BigDecimal.ZERO));
                case 9 -> burrito.addRegularTopping(new RegularToppings("Corn", BigDecimal.ZERO));
                case 0 -> System.out.println("Basic toppings finished");
                default -> System.out.println("Error, pick a choice listed above");
            }

        } while (toppingChoice !=0);





        //step four builder salsa

        //asking to add regular topping of salsa
        String salsaChoice = Console.promptForString("Would you like to add salsa? (Yes/No): ");

        while (!salsaChoice.equalsIgnoreCase("yes") && !salsaChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            salsaChoice = Console.promptForString("Would you like salsa? (Yes/No): ");
        }

        boolean salsa = salsaChoice.equalsIgnoreCase("yes");
        burrito.setSalsa(salsa);

        //step five builder queso

        //asking to add regular topping of queso

        String quesoChoice = Console.promptForString("would you like to add queso: ");

        while (!quesoChoice.equalsIgnoreCase("yes") && !quesoChoice.equalsIgnoreCase("no")) {
            System.out.println("Please enter a valid input.");
            quesoChoice = Console.promptForString("Would you like queso? (Yes/No): ");

        }
        boolean queso = quesoChoice.equalsIgnoreCase("yes");
        burrito.setQueso(queso);
        //summary of burrito so far
        System.out.println("\n********** BURRITO SUMMARY **********");
        System.out.println("Shell: " + burrito.getShell());

        System.out.println("Regular Toppings:");

        for (RegularToppings topping : burrito.getRegularToppings()) {
            System.out.println("- " + topping.getName());
        }

        System.out.println("Premium Toppings: ");

        for (PremiumToppings topping : burrito.getPremiumToppings()) {
            if(topping.isExtra()){
                System.out.println("- " + topping.getName() + " (Extra)");
            } else {
                System.out.println("- " + topping.getName());
            }
        }

        if (burrito.isSalsa()) {
            System.out.println("Salsa: Yes");
        }
        if (burrito.isQueso()) {
            System.out.println("Queso: Yes");
        }


        System.out.println("Price: $" + burrito.getPrice());
        System.out.println("\n**********************************");
        //adds the order of burrito into the system
        order.addEntree(burrito);
        System.out.println("Success! Burrito has been added to the cart.");
        System.out.println("**********************************\n");
    }

    public void addDrink(Order order) {

        System.out.println("""
                *********************************************************
                *                    DRINK SELECTION                    *
                *********************************************************
                *                                                       *
                *  [1] Coca-Cola                                        *
                *  [2] Diet Coke                                        *
                *  [3] Coke Zero                                        *
                *  [4] Dr Pepper                                        *
                *  [5] Sprite                                           *
                *  [6] Ginger ale                                       *
                *  [7] Root Beer                                        *
                *  [8] Fanta Orange                                     *
                *  [9] Fuze tea                                         *
                *  [10] Mountain Dew                                    *
                *  [11] Water                                           *
                *                                                       *
                *********************************************************
                *  [0] No Drink                                         *
                *********************************************************
                """);

        int drinkChoice = Console.promptForInt("Select which drink you would like: ");

        while (drinkChoice < 0 || drinkChoice > 11) {
            System.out.println("Error, select an option listed above");
            drinkChoice = Console.promptForInt("Select which drink you would like: ");
        }
        // opt for no drink
        if (drinkChoice == 0) {
            return;
        }

        String name = switch (drinkChoice) {
            case 1 -> "Coca-Cola";
            case 2 -> "Diet Coke";
            case 3 -> "Coke Zero";
            case 4 -> "Dr Pepper";
            case 5 -> "Sprite";
            case 6 -> "Ginger ale";
            case 7 -> "Root Beer";
            case 8 -> "Fanta Orange";
            case 9 -> "Fuze tea";
            case 10 -> "Mountain Dew";
            case 11 -> "Water";
            default -> throw new IllegalArgumentException("Invalid drink selection");
        };
        System.out.println("""
                
                *********************************************************
                *                    SIZE SELECTION                     *
                *********************************************************
                *                                                       *
                *  [1] Small                                    $2.00   *
                *  [2] Medium                                   $2.50   *
                *  [3] Large                                    $3.00   *
                *                                                       *
                *********************************************************
                *  [0] Cancel Drink                                     *
                *********************************************************
                """);

        int drinkSize = Console.promptForInt("Select which size you would like: ");

        while (drinkSize < 0 || drinkSize > 3) {
            System.out.println("Error, select an option listed above");
            drinkSize = Console.promptForInt("Select which size you would like: ");
        }
        // opt for no drink
        if (drinkSize == 0) {
            return;
        }

        String size = switch (drinkSize) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> throw new IllegalArgumentException("Invalid size selection");
        };
        //making new drink object showing it to user and adding it to the system
        Drink drink = new Drink(name, size);

        System.out.println("********** DRINK SUMMARY **********");
        System.out.println("Drink: " + drink.getName());
        System.out.println("Size: " + drink.getSize());
        System.out.println("Price: $" + drink.getPrice());
        System.out.println("**********************************");

        order.addDrink(drink);
        System.out.println("Success! Drink has been added to the cart.");
        System.out.println("**********************************\n");
    }

    public void addChipsAndSalsa(Order order) {



        System.out.println("""
                *********************************************************
                *                CHIPS & SALSA - $1.50                  *
                *********************************************************
                *                                                       *
                *  [1] Salsa Verde                                      *
                *  [2] Salsa Roja                                       *
                *  [3] Chipotle                                         *
                *  [4] Habanero                                         *
                *  [5] Extra Hot                                        *
                *                                                       *
                *********************************************************
                *  [0] Cancel Chips & Salsa                             *
                *********************************************************
                """);

        int salsaChoice = Console.promptForInt("Select which salsa you would like: ");

        while (salsaChoice < 0 || salsaChoice > 5) {
            System.out.println("Error, select an option listed above");
            salsaChoice = Console.promptForInt("Select which salsa you would like: ");
        }
        // opt for no chips and salsa
        if (salsaChoice == 0) {
            return;
        }

        String salsa = switch (salsaChoice) {
            case 1 -> "Salsa Verde";
            case 2 -> "Salsa Roja";
            case 3 -> "Chipotle";
            case 4 -> "Habanero";
            case 5 -> "Extra Hot";
            default -> throw new IllegalArgumentException("Invalid salsa selection");
        };

        System.out.println("Would you like to add a side of queso for $0.50?");
        System.out.println("[1] Yes");
        System.out.println("[2] No");

        int quesoChoice = Console.promptForInt("Enter your choice: ");

        while (quesoChoice != 1 && quesoChoice != 2) {
            System.out.println("Error, select an option listed above");
            quesoChoice = Console.promptForInt("Enter your choice: ");
        }

        //makes the selection into a boolean
        boolean sideQueso = quesoChoice == 1;

        //making new chips object and adding it to system and shows it to customer
        ChipsAndSalsa chips = new ChipsAndSalsa(salsa, sideQueso);

        System.out.println("\n********** CHIPS & SALSA SUMMARY **********");
        System.out.println("Salsa: " + chips.getSalsaType());
        if (chips.isQueso()) {
            System.out.println("With Queso: Yes");
        }
        System.out.println("Price: $" + chips.getPrice());
        System.out.println("**********************************\n");

        order.addChips(chips);

        System.out.println("Success! Chips have been added to the cart ");
    }

    public void viewCart(Order order) {

            System.out.println("\n********** YOUR CART **********");

            int itemNumber = 1;

            System.out.println("\nEntrees:");

            //loops to determine what items are in the cart and show them
            for (Entree entree : order.getEntrees()) {

                if (entree instanceof Taco) {
                    System.out.println("[" + itemNumber + "] Taco $" + entree.getPrice());

                } else if  (entree instanceof Burrito) {
                    System.out.println("[" + itemNumber + "] Burrito $" + entree.getPrice());
                }

                itemNumber++;
            }


            System.out.println("Drinks: ");
            for (Drink drink : order.getDrinks()) {
                System.out.println("[" + itemNumber+ "] "+ drink.getSize() +" "+ drink.getName() +" $" + drink.getPrice());
                itemNumber++;
            }
            System.out.println("Sides:");
            for (ChipsAndSalsa chips : order.getChips()) {
                System.out.println("["+itemNumber+"] Chips and Salsa ("+chips.getSalsaType()+") $"+chips.getPrice() );
                itemNumber++;
            }
            System.out.println("\n**********************************");
        System.out.println("Total: $" +order.getTotalPrice());
        System.out.println("**********************************");
    }

    public boolean checkout(Order order) {

        System.out.println("\n********** CHECKOUT **********");

        viewCart(order);

        System.out.println("Would you like to confirm your order?");
        System.out.println("[1] Confirm Order");
        System.out.println("[2] Return to Order Menu");

        int checkoutChoice = Console.promptForInt("Enter your choice: ");

        while (checkoutChoice != 1 && checkoutChoice != 2) {
            System.out.println("Error, select an option listed above");
            checkoutChoice = Console.promptForInt("Enter your choice: ");
        }

        if (checkoutChoice == 1) {

            ReceiptFile.saveReceiptFile(order);

            System.out.println("Thank you for your order! It will be out shortly");
            return true;
        } else {
            System.out.println("Returning back to order screen\n");
            return false;
        }
        }



}



