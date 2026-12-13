/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author eslammohamed
 */
import java.util.ArrayList;

public class Restaurant {
    private ArrayList<MenuItem> menu = new ArrayList<>();
    private ArrayList<Table> tables = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();

    public void addMenuItem(MenuItem item) { menu.add(item); }
    public void addTable(Table table) { tables.add(table); }
    public void addOrder(Order order) { orders.add(order); }

    public ArrayList<MenuItem> getMenu() { return menu; }

    public void showMenu() {
        System.out.println("===== MENU =====");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).getDetails());
        }
    }

    public void showFreeTables() {
        System.out.println("Free tables:");
        for (Table t : tables) {
            if (!t.isOccupied()) {
                System.out.println("Table " + t.getNumber());
            }
        }
    }

    // returns null if there is no table with this number
    public Table getTableByNumber(int number) {
        for (Table t : tables) {
            if (t.getNumber() == number) {
                return t;
            }
        }
        return null;
    }
}