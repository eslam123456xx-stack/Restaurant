package main;

public class Food extends MenuItem {
    

    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public String getDetails() {
        return "Food: " + getName() + " - " + getPrice() + " EGP";
    }
}