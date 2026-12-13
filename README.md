# Restaurant System

A Java Swing application that simulates a restaurant: users view the menu, create an order for a free table, add items, see the receipt, and pay by cash or card.

## OOP Concepts
- **Abstraction:** abstract class `MenuItem`
- **Inheritance:** `Food` and `Drink` extend `MenuItem`
- **Polymorphism:** `getDetails()` and `pay()` behave differently per class
- **Interface:** `Payment`, implemented by `CashPayment` and `CardPayment`
- **Encapsulation:** private fields with getters/setters
- **Composition:** `Order` has a `Table` and a list of `MenuItem`

## Classes
`MenuItem`, `Food`, `Drink`, `Table`, `Order`, `Restaurant`, `Payment`, `CashPayment`, `CardPayment`, `RestaurantGUI`

## How to Run
1. Put all `.java` files in one folder.
2. Compile: `javac *.java`
3. Run: `java RestaurantGUI`

## Team
- Eslam Mohamed
- Anas Waleed
- Ata hamdy 
