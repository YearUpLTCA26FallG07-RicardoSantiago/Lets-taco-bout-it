package com.pluralsight.entrees;

import java.math.BigDecimal;

public class Taco extends Entree{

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
    }
}
