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
            System.out.println("       WELCOME TO");
            System.out.println("       PIZZA-LICIOUSS");
            System.out.println("   Fresh Choices. Delicious Bites.");
            System.out.println("================================");
            System.out.println("1. Let's Get Ordering!");
            System.out.println("2. Exit");
            System.out.print("\nWhat can we get started for you? ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                order = new Order();
                displayOrderMenu();
            } else if (choice.equals("2")) {
                System.out.println("\nThank you for stopping by PIZZA-LICIOUSS!");
                System.out.println("We hope to see you again soon!");
                running = false;
            } else {
                System.out.println("\nOops! That wasn't an option. Try again!");
            }
        }
    }

    //displays the menu for an active order
    private void displayOrderMenu() {
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n================================");
            System.out.println("      LET'S BUILD YOUR ORDER!");
            System.out.println("================================");
            System.out.println("1. Build Your Pizza");
            System.out.println("2. Grab a Drink");
            System.out.println("3. Add Garlic Knots");
            System.out.println("4. Review My Order");
            System.out.println("5. Ready to Checkout?");
            System.out.println("6. Cancel My Order");
            System.out.print("\nWhat's next? ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\nLet's create your perfect pizza!");
                    break;
                case "2":
                    System.out.println("\nLet's find you something refreshing!");
                    break;
                case "3":
                    System.out.println("\nYou can never go wrong with garlic knots!");
                    break;
                case "4":
                    System.out.println("\nLet's take a look at what you've ordered!");
                    break;
                case "5":
                    System.out.println("\nLet's get your order ready!");
                    break;
                case "6":
                    System.out.println("\nYour order has been cancelled.");
                    System.out.println("No worries! Come back when you're hungry!");
                    ordering = false;
                    break;
                default:
                    System.out.println("\nOops! That wasn't an option. Try again!");
            }
        }
    }
}