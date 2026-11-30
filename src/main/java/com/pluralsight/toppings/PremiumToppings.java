package com.pluralsight.toppings;

import java.math.BigDecimal;

public class PremiumToppings {

    private String name;
    private BigDecimal price;

    public PremiumToppings(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
