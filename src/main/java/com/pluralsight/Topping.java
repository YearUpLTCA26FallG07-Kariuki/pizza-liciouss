package com.pluralsight;

public class Topping {

    // stores the name of the topping
    private String name;

    // identifies if the topping is meat, cheese, or regular
    private String category;

    // keeps track of how many portions the customer wants
    private int quantity;

    // creates a topping with its name, category, and quantity
    public Topping(String name, String category, int quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    // returns the topping name
    public String getName() {
        return name;
    }

    // returns the topping category
    public String getCategory() {
        return category;
    }

    // returns the topping quantity
    public int getQuantity() {
        return quantity;
    }
}