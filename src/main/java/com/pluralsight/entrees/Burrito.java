package com.pluralsight.entrees;

import java.math.BigDecimal;
import com.pluralsight.toppings.PremiumToppings;

public class Burrito extends Entree{

    //inheritance from entree parent
    public Burrito(String shell, boolean salsa, boolean queso) {
        super(shell, salsa, queso);
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal price = new BigDecimal("8.50");

        for (PremiumToppings topping : getPremiumToppings()) {
            price = price.add(getPremiumToppingsPrice(topping));
        }

        return price;
    }

    private BigDecimal getPremiumToppingsPrice(PremiumToppings topping) {

        if (topping.getType().equalsIgnoreCase("meat")) {

            if (topping.isExtra()) {
                return new BigDecimal("4.50");
            } else {
                return new BigDecimal("3.00");
            }
        }
        else if (topping.getType().equalsIgnoreCase("cheese")) {

            if (topping.isExtra()) {
                return new BigDecimal("3.15");
            } else {
                return new BigDecimal("2.25");
            }
        }
        //exception handling for prem toppings
        throw new IllegalArgumentException("Invalid premium topping");
    }
}
