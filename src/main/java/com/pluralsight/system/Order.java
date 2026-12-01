package com.pluralsight.system;

import com.pluralsight.additionals.ChipsAndSalsa;
import com.pluralsight.additionals.Drink;
import com.pluralsight.entrees.Entree;
import java.math.BigDecimal;

import java.util.ArrayList;

public class Order {

    //adds other class info in form of list
    private ArrayList<Entree> entrees = new ArrayList<>();
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<ChipsAndSalsa> chips = new ArrayList<>();

    public ArrayList<Entree> getEntrees() {
        return entrees;
    }

    public ArrayList<Drink> getDrinks() {
        return drinks;
    }

    public ArrayList<ChipsAndSalsa> getChips() {
        return chips;
    }

    //makes it possible to add/remove all items listed above
    public void addEntree(Entree entree) {
        entrees.add(entree);
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addChips(ChipsAndSalsa chip) {
        chips.add(chip);
    }

    public void removeEntree(Entree entree) {
        entrees.remove(entree);
    }

    public void removeDrink(Drink drink) {
        drinks.remove(drink);
    }

    public void removeChips(ChipsAndSalsa chip) {
        chips.remove(chip);
    }

    //calculating all the prices of the three arraylist
    public BigDecimal getTotalPrice() {
        BigDecimal total = BigDecimal.ZERO;

        for (Entree entree : entrees) {
            total = total.add(entree.getPrice());
        }

        for (Drink drink : drinks) {
            total = total.add(drink.getPrice());
        }

        for (ChipsAndSalsa sides : chips) {
            total = total.add(sides.getPrice());
        }

        return total;


    }
}

