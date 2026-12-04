package com.pluralsight.system;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.pluralsight.entrees.Entree;
import com.pluralsight.entrees.Taco;
import com.pluralsight.entrees.Burrito;
import com.pluralsight.toppings.PremiumToppings;
import com.pluralsight.toppings.RegularToppings;
import com.pluralsight.additionals.Drink;
import com.pluralsight.additionals.ChipsAndSalsa;

public class ReceiptFile {

    public static boolean saveReceiptFile(Order order) {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy hh-mm-ss-a");

        String fileName = "receipts/" + now.format(formatter) + ".txt";

        //making amd formatting the receipt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("Date: " + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
            writer.newLine();

            writer.write("Time: " + now.format(DateTimeFormatter.ofPattern("hh:mm a")));
            writer.newLine();
            writer.newLine();

            //entrees
            writer.write("ENTREES:");
            writer.newLine();
            writer.write("*************************");
            writer.newLine();

            //cart  for loop to list entrees
            for (Entree entree : order.getEntrees()) {

                if (entree instanceof Taco) {
                    writer.write("Taco $" + entree.getPrice());

                } else if (entree instanceof Burrito) {
                    writer.write("Burrito $" + entree.getPrice());
                }

                writer.newLine();

                //list the shell
                writer.write("  Shell: " + entree.getShell());
                writer.newLine();
                writer.write("*************************");
                writer.newLine();

                //list reg toppings
                for (RegularToppings topping : entree.getRegularToppings()) {
                    writer.write("  " + topping.getName());
                    writer.newLine();
                }

                //list premium toppings
                for (PremiumToppings topping : entree.getPremiumToppings()) {
                    if (topping.isExtra()) {
                        writer.write("  " + topping.getName() + " (Extra)");
                    } else {
                        writer.write("  " + topping.getName());
                    }
                    writer.newLine();
                }

                // List salsa
                if (entree.isSalsa()) {
                    writer.write("  Salsa: Yes");
                } else {
                    writer.write("  Salsa: No");
                }
                writer.newLine();

                // List queso
                if (entree.isQueso()) {
                    writer.write("  Queso: Yes");
                } else {
                    writer.write("  Queso: No");
                }
                writer.newLine();
                writer.write("*************************");
                writer.newLine();
            }

            // List drinks
            writer.write("DRINKS:");
            writer.newLine();
            writer.write("*************************");
            writer.newLine();

            for (Drink drink : order.getDrinks()) {
                writer.write(drink.getSize() + " " + drink.getName() + " $" + drink.getPrice());
                writer.newLine();
                writer.write("*************************");
                writer.newLine();
            }

            // List sides
            writer.write("SIDES:");
            writer.newLine();
            writer.write("*************************");
            writer.newLine();

            for (ChipsAndSalsa chips : order.getChips()) {

                writer.write("Chips & Salsa $" + chips.getPrice());
                writer.newLine();

                writer.write("  Salsa: " + chips.getSalsaType());
                writer.newLine();

                if (chips.isQueso()) {
                    writer.write("  Queso: Yes");
                } else {
                    writer.write("  Queso: No");
                }

                writer.newLine();
                writer.write("*************************");
                writer.newLine();
            }

            //Total Price
            writer.newLine();
            writer.write("Total: $" + order.getTotalPrice());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
            return false;
        }
        return true;
    }
}