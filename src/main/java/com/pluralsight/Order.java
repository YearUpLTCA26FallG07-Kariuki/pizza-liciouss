package com.pluralsight;

import java.util.ArrayList;

public class Order {

    //stores all items added to the order
    private ArrayList<OrderItem> items;

    //creates a new empty order
    public Order() {
        items = new ArrayList<>();
    }

    //adds an item to the order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    //removes an item from the order
    public void removeItem(OrderItem item) {
        items.remove(item);
    }

    //returns a copy of all items in the order
    public ArrayList<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    //calculates the total price of the order
    public double getTotal() {
        double total = 0.0;

        for (OrderItem item : items) {
            total += item.getPrice();
        }

        return total;
    }

    //checks if the order contains a pizza
    public boolean hasPizza() {
        for (OrderItem item : items) {
            if (item instanceof Pizza) {
                return true;
            }
        }

        return false;
    }

    // checks if the order contains a drink or garlic knots
    public boolean hasOtherItems() {
        for (OrderItem item : items) {
            if (item instanceof Drink || item instanceof GarlicKnots) {
                return true;
            }
        }

        return false;
    }

    //checks if the order is allowed to continue to checkout
    public boolean isValid() {
        return hasPizza() || hasOtherItems();
    }
}