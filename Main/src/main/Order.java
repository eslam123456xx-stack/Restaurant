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

public class Order {
    private Table table;
    private ArrayList<MenuItem> items = new ArrayList<>();
    private String status;

    public Order(Table table) {
        this.table = table;
        this.status = "PLACED";
    }

    public Table getTable() { return table; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double getTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // used by the GUI: returns the receipt as text
    public String getReceipt() {
        String s = "Table " + table.getNumber() + "\n";
        for (MenuItem item : items) {
            s += item.getDetails() + "\n";
        }
        s += "Total: " + getTotal() + " EGP";
        return s;
    }
//تطبع الفاتوره لكن في ال console
    public void printReceipt() {
        System.out.println("------ Receipt (Table " + table.getNumber() + ") ------");
        for (MenuItem item : items) {
            System.out.println(item.getDetails());
        }
        System.out.println("Total: " + getTotal() + " EGP");
        System.out.println("-----------------------------");
    }
}
