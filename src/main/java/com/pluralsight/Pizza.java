package com.pluralsight;

import java.util.ArrayList;

public class Pizza implements OrderItem {

    //stores the pizza size, crust type, and stuffed crust choice
    private String size;
    private String crust;
    private boolean stuffedCrust;

    //stores the toppings, sauces, and sides selected by the customer
    private ArrayList<Topping> toppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;

    //creates a pizza with its basic choices
    public Pizza(String size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;

        //creates empty lists to hold the customer's choices
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }

    //adds a topping to the pizza
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    //adds a sauce to the pizza
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    //adds a side to the pizza
    public void addSide(String side) {
        sides.add(side);
    }

    //returns the pizza size
    public String getSize() {
        return size;
    }

    //returns the crust type
    public String getCrust() {
        return crust;
    }

    //returns the stuffed crust choice
    public boolean hasStuffedCrust() {
        return stuffedCrust;
    }

    //returns a copy of the selected toppings
    public ArrayList<Topping> getToppings() {
        return new ArrayList<>(toppings);
    }

    //returns a copy of the selected sauces
    public ArrayList<String> getSauces() {
        return new ArrayList<>(sauces);
    }

    //returns a copy of the selected sides
    public ArrayList<String> getSides() {
        return new ArrayList<>(sides);
    }

    //calculates the total price of the pizza
    @Override
    public double getPrice() {
        double total = 0.0;

        //sets the starting price based on pizza size
        if (size.equalsIgnoreCase("Personal")) {
            total = 8.50;
        } else if (size.equalsIgnoreCase("Medium")) {
            total = 12.00;
        } else if (size.equalsIgnoreCase("Large")) {
            total = 16.50;
        }

        //adds the cost of premium toppings
        for (Topping topping : toppings) {
            int quantity = topping.getQuantity();

            if (quantity > 0) {

                if (topping.getCategory().equalsIgnoreCase("meat")) {

                    if (size.equalsIgnoreCase("Personal")) {
                        total += 1.00 + (quantity - 1) * 0.50;
                    } else if (size.equalsIgnoreCase("Medium")) {
                        total += 2.00 + (quantity - 1) * 1.00;
                    } else if (size.equalsIgnoreCase("Large")) {
                        total += 3.00 + (quantity - 1) * 1.50;
                    }

                } else if (topping.getCategory().equalsIgnoreCase("cheese")) {

                    if (size.equalsIgnoreCase("Personal")) {
                        total += 0.75 + (quantity - 1) * 0.30;
                    } else if (size.equalsIgnoreCase("Medium")) {
                        total += 1.50 + (quantity - 1) * 0.60;
                    } else if (size.equalsIgnoreCase("Large")) {
                        total += 2.25 + (quantity - 1) * 0.90;
                    }
                }
            }
        }

        return total;
    }

    //provides a description of the pizza
    @Override
    public String getDescription() {
        String description = size + " Pizza - " + crust + " Crust";

        if (stuffedCrust) {
            description += ", Stuffed Crust";
        }

        description += "\nToppings: ";

        if (toppings.isEmpty()) {
            description += "None";
        } else {
            for (Topping topping : toppings) {
                description += topping.getName() + " (" + topping.getQuantity() + "), ";
            }

            description = description.substring(0, description.length() - 2);
        }

        description += "\nSauces: ";

        if (sauces.isEmpty()) {
            description += "None";
        } else {
            for (String sauce : sauces) {
                description += sauce + ", ";
            }

            description = description.substring(0, description.length() - 2);
        }

        description += "\nSides: ";

        if (sides.isEmpty()) {
            description += "None";
        } else {
            for (String side : sides) {
                description += side + ", ";
            }

            description = description.substring(0, description.length() - 2);
        }

        return description;
    }
}