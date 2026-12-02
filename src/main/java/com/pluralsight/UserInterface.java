package com.pluralsight;

import java.util.Scanner;

public class UserInterface {

    //allows the customer to enter menu choices
    private Scanner scanner;

    //stores the current customer order
    private Order order;

    //creates the user interface
    public UserInterface() {
        scanner = new Scanner(System.in);
    }

    //displays the main application menu
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n================================");
            System.out.println("          PIZZA-LICIOUSS");
            System.out.println("================================");
            System.out.println("1. Start New Order");
            System.out.println("2. Exit");
            System.out.print("\nPlease select an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                order = new Order();
                displayOrderMenu();
            } else if (choice.equals("2")) {
                System.out.println("\nThank you for visiting PIZZA-LICIOUS!");
                running = false;
            } else {
                System.out.println("\nInvalid selection. Please try again.");
            }
        }
    }

    //displays the menu for an active order
    private void displayOrderMenu() {
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n================================");
            System.out.println("           YOUR ORDER");
            System.out.println("================================");
            System.out.println("1. Add Pizza");
            System.out.println("2. Add Drink");
            System.out.println("3. Add Garlic Knots");
            System.out.println("4. View Order");
            System.out.println("5. Checkout");
            System.out.println("6. Cancel Order");
            System.out.print("\nPlease select an option: ");
