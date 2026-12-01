package com.pluralsight;

public class GarlicKnots implements OrderItem {

    //stores the quantity of garlic knots ordered
    private int quantity;

    //creates garlic knots with the selected quantity
    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    //returns the quantity ordered
    public int getQuantity() {
        return quantity;
    }

    //calculates the total price of the garlic knots
    @Override
    public double getPrice() {
        return quantity * 1.50;
    }

    //provides a description of the garlic knots
    @Override
    public String getDescription() {
        return quantity + " Garlic Knots";
    }
}