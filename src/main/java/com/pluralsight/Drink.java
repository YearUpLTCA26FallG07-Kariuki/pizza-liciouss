package com.pluralsight;

public class Drink implements OrderItem {

    // stores the drink size and flavor
    private String size;
    private String flavor;

    // creates a drink with its size and flavor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // returns the drink size
    public String getSize() {
        return size;
    }
