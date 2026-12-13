package main;


import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
               // إنشاء النافذة وتشغيلها
        // invokeLater بتشغل واجهة Swing في الـ Thread المخصص لها
     
           SwingUtilities.invokeLater(() ->
            new RestaurantGUI().setVisible(true)
        );
      /*  Scanner input = new Scanner(System.in);
        Restaurant restaurant = new Restaurant();

        // sample data
        restaurant.addMenuItem(new Food("Burger", 50));
        restaurant.addMenuItem(new Food("Pizza", 80));
        restaurant.addMenuItem(new Drink("Orange Juice", 20));
        restaurant.addMenuItem(new Drink("Cola", 15));

        restaurant.addTable(new Table(1));
        restaurant.addTable(new Table(2));
        restaurant.addTable(new Table(3));

        int choice;
        do {
            System.out.println("\n1. Show menu");
            System.out.println("2. New order");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            if (choice == 1) {
                restaurant.showMenu();

            } else if (choice == 2) {
                restaurant.showFreeTables();
                System.out.print("Table number: ");
                Table table = restaurant.getTableByNumber(input.nextInt());

                if (table == null || table.isOccupied()) {
                    System.out.println("Invalid or occupied table.");
                    continue;
                }

                table.occupy();
                Order order = new Order(table);
                restaurant.addOrder(order);

                // add items
                int itemNumber;
                do {
                    restaurant.showMenu();
                    System.out.print("Item number (0 to finish): ");
                    itemNumber = input.nextInt();
                    if (itemNumber >= 1 && itemNumber <= restaurant.getMenu().size()) {
                        order.addItem(restaurant.getMenu().get(itemNumber - 1));
                    }
                } while (itemNumber != 0);

                order.printReceipt();

                // payment
                System.out.print("Pay by: 1. Cash  2. Card: ");
                Payment payment;
                if (input.nextInt() == 1) {
                    payment = new CashPayment();
                } else {
                    payment = new CardPayment();
                }
                payment.pay(order.getTotal());

                order.setStatus("PAID");
                table.free();
            }
        } while (choice != 0);

        System.out.println("Goodbye!");*/
    }
}