/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author eslammohamed
 */
public class Table {
    //Encapsulation
    private int number;
    private boolean occupied;

    public Table(int number) {
        this.number = number;
        this.occupied = false;   // a new table starts free
    }

    public int getNumber() { return number; }
    public boolean isOccupied() { return occupied; }

    public void occupy() { occupied = true; }
    public void free() { occupied = false; }
}
