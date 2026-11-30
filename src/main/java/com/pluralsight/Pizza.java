package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements OrderItem {

    // stores the pizza size, crust type, and stuffed crust choice
    private String size;
    private String crust;
    private boolean stuffedCrust;

    // stores the toppings and sauces selected by the customer
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;

    // creates a pizza with its basic choices
    public Pizza(String size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;

        // creates empty lists to hold the customer's choices
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
    }

    // adds a topping to the pizza
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // adds a sauce to the pizza
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    // returns the pizza size
    public String getSize() {
        return size;
    }

    // returns the crust type
    public String getCrust() {
        return crust;
    }

    // returns the stuffed crust choice
    public boolean hasStuffedCrust() {
        return stuffedCrust;
    }

    // returns the selected toppings
    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    // returns the selected sauces
    public ArrayList<String> getSauces() {
        return sauces;
    }

    // required by the OrderItem interface
    @Override
    public double getPrice() {
        return 0.0;
    }

    // required by the OrderItem interface
    @Override
    public String getDescription() {
        return "";
    }
}