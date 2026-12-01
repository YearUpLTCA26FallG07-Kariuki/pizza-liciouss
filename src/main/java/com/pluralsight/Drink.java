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

    // returns the drink flavor
    public String getFlavor() {
        return flavor;
    }

    //calculates the drink price based on size
    @Override
    public double getPrice() {
        if (size.equalsIgnoreCase("Small")) {
            return 2.00;
        } else if (size.equalsIgnoreCase("Medium")) {
            return 2.50;
        } else if (size.equalsIgnoreCase("Large")) {
            return 3.00;
        }

        return 0.0;
    }

    // provides a description of the drink
    @Override
    public String getDescription() {
        return size + " " + flavor;
    }
}