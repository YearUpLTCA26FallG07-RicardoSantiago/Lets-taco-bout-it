package com.pluralsight.additionals;

import java.math.BigDecimal;

public class Drink {

    private String name;
    private String size;

    public Drink(String name, String size) {
        this.name = name;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
    }

    public BigDecimal getPrice() {

        //price calc based on size of drink
         if (size.equalsIgnoreCase("small")) {
            return new BigDecimal("2.00");
        } else if (size.equalsIgnoreCase("medium")) {
             return new BigDecimal("2.50");
         } else if (size.equalsIgnoreCase("large")) {
             return new BigDecimal("3.00");
         }//exception handling tom only take the three previous sizes
         throw new IllegalArgumentException("Invalid drink size");
    }
}

