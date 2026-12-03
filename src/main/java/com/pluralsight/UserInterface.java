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
            System.out.println("0. Exit");
            System.out.print("\nWhat can we get started for you? ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                order = new Order();
                displayOrderMenu();
            } else if (choice.equals("0")) {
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
                    addPizza();
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addGarlicKnots();
                    break;
                case "4":
                    displayOrder();
                    break;
                case "5":
                    if (checkout()) {
                        ordering = false;
                    }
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

    //displays the items in the current order
    private void displayOrder() {
        System.out.println("\n================================");
        System.out.println("          ORDER REVIEW");
        System.out.println("================================");

        if (order.getItems().isEmpty()) {
            System.out.println("Your order is currently empty.");
            return;
        }

        //displays each item in the order
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getDescription());
            System.out.printf("Price: $%.2f%n", item.getPrice());
            System.out.println("--------------------------------");
        }

        System.out.printf("ORDER TOTAL: $%.2f%n", order.getTotal());
        System.out.println("================================");
    }

    //allows the customer to confirm and complete checkout
    private boolean checkout() {
        System.out.println("\n================================");
        System.out.println("             CHECKOUT");
        System.out.println("================================");

        //checks if the order contains a pizza or another item
        if (!order.isValid()) {
            System.out.println("Your order is empty!");
            System.out.println("Please add a pizza, drink, or garlic knots before checkout.");
            return false;
        }

        displayOrder();

        System.out.print("\nWould you like to confirm your order? (yes/no): ");
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            //saves the completed order as a receipt
            ReceiptManager receiptManager = new ReceiptManager();
            receiptManager.saveReceipt(order);

            System.out.println("\nYour order is complete!");
            System.out.println("Thank you for choosing PIZZA-LICIOUSS!");
            return true;

        } else {
            System.out.println("\nCheckout cancelled. You can continue editing your order.");
            return false;
        }
    }

    //allows the customer to customize a pizza
    private void addPizza() {
        System.out.println("\n================================");
        System.out.println("       BUILD YOUR PIZZA");
        System.out.println("================================");

        System.out.println("Choose your pizza size:");
        System.out.println("1. Personal - $8.50");
        System.out.println("2. Medium - $12.00");
        System.out.println("3. Large - $16.50");
        System.out.print("Enter your choice: ");

        String sizeChoice = scanner.nextLine();
        String size;

        if (sizeChoice.equals("1")) {
            size = "Personal";
        } else if (sizeChoice.equals("2")) {
            size = "Medium";
        } else if (sizeChoice.equals("3")) {
            size = "Large";
        } else {
            System.out.println("That size isn't available. Let's try again.");
            return;
        }

        System.out.println("\nChoose your crust:");
        System.out.println("1. Thin");
        System.out.println("2. Regular");
        System.out.println("3. Thick");
        System.out.println("4. Cauliflower");
        System.out.print("Enter your choice: ");

        String crustChoice = scanner.nextLine();
        String crust;

        if (crustChoice.equals("1")) {
            crust = "Thin";
        } else if (crustChoice.equals("2")) {
            crust = "Regular";
        } else if (crustChoice.equals("3")) {
            crust = "Thick";
        } else if (crustChoice.equals("4")) {
            crust = "Cauliflower";
        } else {
            System.out.println("That crust isn't available. Let's try again.");
            return;
        }

        System.out.print("\nWould you like stuffed crust? (yes/no): ");
        String stuffedChoice = scanner.nextLine();
        boolean stuffedCrust = stuffedChoice.equalsIgnoreCase("yes");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        addPremiumToppings(pizza, size);
        addRegularToppings(pizza);
        addSauces(pizza);

        order.addItem(pizza);

        System.out.println("\nYour pizza has been added to your order!");
        System.out.printf("Pizza price: $%.2f%n", pizza.getPrice());
    }

    //allows the customer to add multiple meat and cheese toppings
    private void addPremiumToppings(Pizza pizza, String size) {
        boolean addingMeat = true;

        while (addingMeat) {
            System.out.println("\nChoose a meat topping:");
            System.out.println("1. Pepperoni");
            System.out.println("2. Sausage");
            System.out.println("3. Ham");
            System.out.println("4. Bacon");
            System.out.println("5. Chicken");
            System.out.println("6. Meatball");
            System.out.println("0. Done adding meat");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            String meat = "";

            switch (choice) {
                case "1": meat = "Pepperoni"; break;
                case "2": meat = "Sausage"; break;
                case "3": meat = "Ham"; break;
                case "4": meat = "Bacon"; break;
                case "5": meat = "Chicken"; break;
                case "6": meat = "Meatball"; break;
                case "0": addingMeat = false; break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }

            if (!meat.isEmpty()) {
                System.out.print("How many portions of " + meat + "? ");
                String quantityInput = scanner.nextLine();

                try {
                    int quantity = Integer.parseInt(quantityInput);

                    if (quantity > 0) {
                        pizza.addTopping(new Topping(meat, "meat", quantity));
                        System.out.println(meat + " added!");
                    } else {
                        System.out.println("Please enter a quantity greater than zero.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        }

        boolean addingCheese = true;

        while (addingCheese) {
            System.out.println("\nChoose a cheese topping:");
            System.out.println("1. Mozzarella");
            System.out.println("2. Parmesan");
            System.out.println("3. Ricotta");
            System.out.println("4. Goat Cheese");
            System.out.println("5. Feta");
            System.out.println("0. Done adding cheese");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            String cheese = "";

            switch (choice) {
                case "1": cheese = "Mozzarella"; break;
                case "2": cheese = "Parmesan"; break;
                case "3": cheese = "Ricotta"; break;
                case "4": cheese = "Goat Cheese"; break;
                case "5": cheese = "Feta"; break;
                case "0": addingCheese = false; break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }

            if (!cheese.isEmpty()) {
                System.out.print("How many portions of " + cheese + "? ");
                String quantityInput = scanner.nextLine();

                try {
                    int quantity = Integer.parseInt(quantityInput);

                    if (quantity > 0) {
                        pizza.addTopping(new Topping(cheese, "cheese", quantity));
                        System.out.println(cheese + " added!");
                    } else {
                        System.out.println("Please enter a quantity greater than zero.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        }
    }

    //allows the customer to add included toppings
    private void addRegularToppings(Pizza pizza) {
        boolean addingToppings = true;

        while (addingToppings) {
            System.out.println("\nChoose an additional topping:");
            System.out.println("1. Onions");
            System.out.println("2. Mushrooms");
            System.out.println("3. Bell Peppers");
            System.out.println("4. Olives");
            System.out.println("5. Tomatoes");
            System.out.println("6. Spinach");
            System.out.println("7. Basil");
            System.out.println("8. Pineapple");
            System.out.println("9. Anchovies");
            System.out.println("0. Done adding toppings");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            String topping = "";

            switch (choice) {
                case "1": topping = "Onions"; break;
                case "2": topping = "Mushrooms"; break;
                case "3": topping = "Bell Peppers"; break;
                case "4": topping = "Olives"; break;
                case "5": topping = "Tomatoes"; break;
                case "6": topping = "Spinach"; break;
                case "7": topping = "Basil"; break;
                case "8": topping = "Pineapple"; break;
                case "9": topping = "Anchovies"; break;
                case "0": addingToppings = false; break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }

            if (!topping.isEmpty()) {
                pizza.addTopping(new Topping(topping, "regular", 1));
                System.out.println(topping + " added!");
            }
        }
    }

    //allows the customer to choose pizza sauces
    private void addSauces(Pizza pizza) {
        boolean addingSauces = true;

        while (addingSauces) {
            System.out.println("\nChoose a sauce:");
            System.out.println("1. Marinara");
            System.out.println("2. Alfredo");
            System.out.println("3. Pesto");
            System.out.println("4. BBQ");
            System.out.println("5. Buffalo");
            System.out.println("6. Olive Oil");
            System.out.println("0. Done adding sauces");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            String sauce = "";

            switch (choice) {
                case "1": sauce = "Marinara"; break;
                case "2": sauce = "Alfredo"; break;
                case "3": sauce = "Pesto"; break;
                case "4": sauce = "BBQ"; break;
                case "5": sauce = "Buffalo"; break;
                case "6": sauce = "Olive Oil"; break;
                case "0": addingSauces = false; break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }

            if (!sauce.isEmpty()) {
                pizza.addSauce(sauce);
                System.out.println(sauce + " added!");
            }
        }
    }

    //allows the customer to order a drink
    private void addDrink() {
        System.out.println("\n================================");
        System.out.println("          GRAB A DRINK");
        System.out.println("================================");
        System.out.println("Choose your drink size:");
        System.out.println("1. Small - $2.00");
        System.out.println("2. Medium - $2.50");
        System.out.println("3. Large - $3.00");
        System.out.print("Enter your choice: ");

        String sizeChoice = scanner.nextLine();
        String size;

        if (sizeChoice.equals("1")) {
            size = "Small";
        } else if (sizeChoice.equals("2")) {
            size = "Medium";
        } else if (sizeChoice.equals("3")) {
            size = "Large";
        } else {
            System.out.println("That drink size isn't available.");
            return;
        }

        System.out.println("\nChoose your drink flavor:");
        System.out.println("1. Coca-Cola");
        System.out.println("2. Sprite");
        System.out.println("3. Fanta");
        System.out.println("4. Dr Pepper");
        System.out.println("5. Lemonade");
        System.out.println("6. Water");
        System.out.print("Enter your choice: ");

        String flavorChoice = scanner.nextLine();
        String flavor;

        switch (flavorChoice) {
            case "1": flavor = "Coca-Cola"; break;
            case "2": flavor = "Sprite"; break;
            case "3": flavor = "Fanta"; break;
            case "4": flavor = "Dr Pepper"; break;
            case "5": flavor = "Lemonade"; break;
            case "6": flavor = "Water"; break;
            default:
                System.out.println("That drink flavor isn't available.");
                return;
        }

        Drink drink = new Drink(size, flavor);
        order.addItem(drink);

        System.out.println("\nYour drink has been added!");
        System.out.println(drink.getDescription());
        System.out.printf("Drink price: $%.2f%n", drink.getPrice());
    }

    //allows the customer to order garlic knots
    private void addGarlicKnots() {
        System.out.println("\n================================");
        System.out.println("         GARLIC KNOTS");
        System.out.println("================================");
        System.out.println("Each garlic knot costs $1.50.");
        System.out.print("How many garlic knots would you like? ");

        String quantityInput = scanner.nextLine();

        try {
            int quantity = Integer.parseInt(quantityInput);

            if (quantity > 0) {
                GarlicKnots knots = new GarlicKnots(quantity);
                order.addItem(knots);

                System.out.println("\nYour garlic knots have been added!");
                System.out.printf("Garlic knots price: $%.2f%n", knots.getPrice());
            } else {
                System.out.println("Please enter a quantity greater than zero.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}