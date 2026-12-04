                                           PIZZA-LICIOUSS
                                    Fresh Choices. Delicious Bites.



                                    What's up with this Project?
PIZZA-LICIOUSS is a Java-based pizza ordering application that simulates the experience of ordering from a customizable pizza shop. Customers can build their own pizzas, choose toppings and sauces, add drinks or garlic knots, and review their order before completing checkout.
This project was created as my second capstone for the Year Up Java Development program. My goal was to build an application that was easy to navigate while putting the Java concepts I learned into practice.
I wanted to keep the ordering experience straightforward without sacrificing the functionality needed to manage orders, calculate prices, and generate receipts.

             Here are the features:
- Custom Pizza Builder
- Customers can customize their pizzas by choosing:
- Pizza sizes: Personal, Medium, and Large.
- Crust options: Thin, Regular, Thick, and Cauliflower.
- Optional stuffed crust.
- Meat toppings such as Pepperoni, Sausage, Ham, Bacon, Chicken, and Meatball.
- Cheese toppings such as Mozzarella, Parmesan, Ricotta, Goat Cheese, and Feta.
- Included regular toppings such as Onions, Mushrooms, Bell Peppers, Olives, Tomatoes, Spinach, Basil, Pineapple, and Anchovies.
- Sauces including Marinara, Alfredo, Pesto, BBQ, Buffalo, and Olive Oil.
- Customers can also add extra portions of premium meat and cheese toppings, with the price calculated according to the selected pizza size.

             Drinks and Garlic Knots

Customers can add drinks in Small, Medium, or Large sizes and choose from several flavors, including Coca-Cola, Sprite, Fanta, Dr Pepper, Lemonade, and Water.
Garlic knots are also available and priced at $1.50 each.

                 Order Management
This project gives  customers the choice to add multiple items to an order.
- Review item descriptions and individual prices.
- View the complete order total.
- Complete checkout or cancel an order.
- Start another order after returning to the home screen.
 Customers can also check out with drinks or garlic knots, getting just a pizza isn't required to complete your order.

                 Receipt Generation
After an order is confirmed, the application automatically creates a receipt and saves it inside a receipts folder.
Each completed order receives its own text file with a date-and-time filename.
Example: 20261203-221612.txt
Receipts include the ordered items, descriptions, individual prices, and final order total.

              The Pizza Base Prices
~Personal: $8.50
~Medium: $12.00
~Large: $16.50

                 The Meat Toppings
~Personal: $1.00 per portion
~Medium: $2.00 per portion
~Large: $3.00 per portion
Additional meat portions cost $0.50, $1.00, and $1.50 respectively, based on pizza size.

                The Cheese Toppings
~Personal: $0.75 per portion
~Medium: $1.50 per portion
~Large: $2.25 per portion

Additional cheese portions cost $0.30, $0.60, and $0.90 respectively, based on pizza size. Regular toppings and sauces are included.

                 Additional Items
~Small Drink: $2.00
~Medium Drink: $2.50
~Large Drink: $3.00
~Garlic Knots: $1.50 each

                                How does the application work?

The application begins with a welcome screen where customers can start a new order or exit.
After starting an order, customers can build a pizza, add a drink, order garlic knots, proceed to checkout, or cancel their order.
Each selected item is added to the current order. The application calculates individual item prices and combines them to determine the final total.
During checkout, customers can review everything in their order before confirming. Once confirmed, a receipt is generated and saved automatically. The application then returns to the home screen, allowing another order to begin.

                     Project Structure
The ava classes under the com.pluralsight package
*Program.java - Starts the application.
*UserInterface.java - Displays menus and handles customer input.
*Order.java - Stores order items and calculates the total.
*OrderItem.java - Interface shared by the different orderable items.
*Pizza.java - Stores pizza selections and calculates pizza prices.
*Topping.java - Stores topping names, categories, and quantities.
*Drink.java - Stores drink selections and calculates drink prices.
*GarlicKnots.java - Stores garlic knot quantities and calculates their price.
*Receipt.java - Builds the receipt content.
*ReceiptManager.java - Creates the receipts folder and saves completed receipts.

                   My UML Class Diagram
The UML diagram illustrates the application's classes and how they connect to one another.


                 Object-Oriented Programming
The application uses separate classes to represent different parts of the ordering system. Each class has its own responsibilities, helping keep the code organized and easier to maintain.

           Interfaces
The OrderItem interface provides a shared structure for pizzas, drinks, and garlic knots. Each class implements its own methods for returning a price and description.

                      Polymorphism
The Order class uses an ArrayList<OrderItem> to store different types of items together. This allows the application to process pizzas, drinks, and garlic knots through the same interface.

            ArrayLists
ArrayLists are used to manage order items, pizza toppings, and sauces. They make it possible to store multiple selections as customers build their orders.

                     My File Handling
Java file-handling classes create the receipts folder and write completed order information into individual text files

           Date and Time
The Java date and time API generates unique timestamp-based receipt filenames
                     
                        Platforms Used
~Java 17
~IntelliJ IDEA
~Maven
~Git and GitHub
~Draw.io

                How to run the application?
1.Clone or download the PIZZA-LICIOUSS repository.
2.Open the project in IntelliJ IDEA.
3.Make sure Java 17 is configured.
4.Locate Program.java inside src/main/java/com/pluralsight.
5.Run the Program class.
6.Follow the menu instructions to place an order.
(Completed receipts will be saved in the project's receipts folder)

                               What I've Learned
Building PIZZA-LICIOUSS gave me the opportunity to take the Java concepts I had been learning and apply them to a working project.
One of the biggest learning experiences was understanding how interfaces and polymorphism work together. I was able to give pizzas, drinks, and garlic knots a shared structure while allowing each item to calculate its own price and provide its own description.
I also gained more experience working with ArrayLists, organizing classes and methods, handling customer input, calculating prices, and saving information to files.
Throughout development, I tested different ordering scenarios, checked price calculations, tried cancelling orders, and verified that receipts were being generated correctly.
This project helped me become more comfortable connecting individual Java classes into a complete program and gave me a better understanding of how object-oriented programming can be applied to real-world situations.

