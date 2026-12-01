package com.pluralsight.additionals;

import java.math.BigDecimal;

public class ChipsAndSalsa {

    private String salsaType;
    private boolean queso;

    public ChipsAndSalsa(String salsaType, boolean queso) {
        this.salsaType = salsaType;
        this.queso = queso;
    }

    public String getSalsaType() {
        return salsaType;
    }

    public boolean isQueso() {
        return queso;
    }

    public BigDecimal getPrice() {

        BigDecimal price = new BigDecimal("1.50");

        if (queso) {
            price = price.add(new BigDecimal("0.50"));
        }
        return price;
    }
}
