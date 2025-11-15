package main.java.com.restaurant.models;

import java.util.Objects;


public class MenuItem {
    private int id;
    private String name;
    private double price;
    private String category;


    public MenuItem(int id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }


    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }


    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }


    @Override
    public String toString() {
        return String.format("%d | %s | Rs.%.2f | %s", id, name, price, category);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MenuItem)) return false;
        MenuItem menuItem = (MenuItem) o;
        return id == menuItem.id;
    }


    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}