package com.pluralsight;

public class Receipt {

    //stores the order being printed on the receipt
    private Order order;

    //creates a receipt for the customer's order
    public Receipt(Order order) {
        this.order = order;
    }

    //builds the receipt as readable text
    public String generateReceipt() {
        String receipt = "";

        receipt += "================================\n";
        receipt += "          PIZZA-LICIOUSS\n";
        receipt += "     Fresh Choices. Delicious Bites.\n";
        receipt += "================================\n\n";

        receipt += "             YOUR RECEIPT\n";
        receipt += "--------------------------------\n";

        //lists each item in the order
        for (OrderItem item : order.getItems()) {
            receipt += item.getDescription() + "\n";
            receipt += String.format("Price: $%.2f%n", item.getPrice());
            receipt += "--------------------------------\n";
        }

        //displays the final order total
        receipt += String.format("TOTAL: $%.2f%n", order.getTotal());

        receipt += "================================\n";
        receipt += "       Thank you for visiting!\n";
        receipt += "          PIZZA-LICIOUSS\n";
        receipt += "================================\n";

        return receipt;
    }
}