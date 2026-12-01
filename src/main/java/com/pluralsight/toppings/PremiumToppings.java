package com.pluralsight.toppings;

public class PremiumToppings {

    private String name;
    private String type;
    private boolean extra;

    public PremiumToppings(String name, String type, boolean extra) {
        this.name = name;
        this.type = type;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public String getType() {
        return type;
    }
}
