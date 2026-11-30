package com.pluralsight.toppings;

import java.math.BigDecimal;

public class PremiumToppings {

    private String name;
    private BigDecimal price;
    private String type;
    private boolean extra;

    public PremiumToppings(String name, BigDecimal price, String type, boolean extra) {
        this.name = name;
        this.price = price;
        this.type = type;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isExtra() {
        return extra;
    }

    public String getType() {
        return type;
    }
}
