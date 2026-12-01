package com.pluralsight.entrees;

import com.pluralsight.toppings.PremiumToppings;

import java.math.BigDecimal;

public class Taco extends Entree {

    //inheritance from entree parent
    public Taco(String shell, boolean salsa, boolean queso, int quantity) {
        super(shell, salsa, queso);
        this.quantity = quantity;

    }

    //Taco specific parameters
    private int quantity;

    public int getQuantity() {
        return quantity;
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal price;

        // getting the price based on taco and quantity
        if (quantity == 1) {
            price = new BigDecimal("3.50");
        } else if (quantity == 3) {
            price = new BigDecimal("5.00");
        } else {
            throw new IllegalArgumentException("Invalid taco quantity");
        }

        //adds charges for premium toppings

        for (PremiumToppings topping : getPremiumToppings()) {
            price = price.add(getPremiumToppingPrice(topping));


        }
        return price;
    }

    private BigDecimal getPremiumToppingPrice(PremiumToppings topping) {

        if (topping.getType().equalsIgnoreCase("meat")) {

            if (quantity == 1) {
                //checking for extra meat
                if (topping.isExtra()) {
                    return new BigDecimal("1.50");
                } else {
                    return new BigDecimal("1.00");
                }

            } else if (quantity == 3) {
                if (topping.isExtra()) {
                    return new BigDecimal("3.00");
                } else {
                    return new BigDecimal("2.00");
                }
            }
        } else if (topping.getType().equalsIgnoreCase("cheese")) {

                if (quantity == 1) {
                    //check for xtra cheese
                    if (topping.isExtra()) {
                        return new BigDecimal("1.05");
                    } else {
                        return new BigDecimal("0.75");
                    }
                }else if (quantity == 3) {

                    if (topping.isExtra()) {
                        return new BigDecimal("2.10");
                    } else {
                        return new BigDecimal("1.50");
                    }
                }
        }
                //exception handling for prem toppings
            throw new IllegalArgumentException("Invalid premium topping / taco quantity");
    }
}


