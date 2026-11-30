package com.pluralsight.entrees;

import java.math.BigDecimal;

public class Burrito extends Entree{

    //inheritance from entree parent
    public Burrito(String shell, boolean salsa, boolean queso) {
        super(shell, salsa, queso);
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
