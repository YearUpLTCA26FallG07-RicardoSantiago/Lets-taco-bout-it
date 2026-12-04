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

public class ReceiptFile {

    public static void saveReceiptFile(Order order) {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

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
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving receipt.");
        }
    }
}