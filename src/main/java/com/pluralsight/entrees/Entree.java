package com.pluralsight.entrees;

import com.pluralsight.toppings.PremiumToppings;
import com.pluralsight.toppings.RegularToppings;

import java.util.ArrayList;

public abstract class Entree {

    private String shell;
    private ArrayList<RegularToppings> regularToppings = new ArrayList<>();
    private ArrayList <PremiumToppings> premiumToppings = new ArrayList<>();
    private boolean salsa;
    private boolean queso;

    public Entree(String shell, boolean salsa, boolean queso) {
        this.shell = shell;
        this.salsa = salsa;
        this.queso = queso;
    }

    public String getShell() {
        return shell;
    }

    public ArrayList<RegularToppings> getRegularToppings() {
        return regularToppings;
    }

    public ArrayList<PremiumToppings> getPremiumToppings() {
        return premiumToppings;
    }

    public boolean isSalsa() {
        return salsa;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setShell(String shell) {
        this.shell = shell;
    }

    public void setSalsa(boolean salsa) {
        this.salsa = salsa;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }
}
