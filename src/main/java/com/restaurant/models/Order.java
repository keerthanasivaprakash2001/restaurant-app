package main.java.com.restaurant.models;

import java.util.LinkedList;


public class Order {
    private int orderId;
    private int customerId;
    private LinkedList<MenuItem> items;


    public Order(int orderId, int customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = new LinkedList<>();
    }


    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public LinkedList<MenuItem> getItems() { return items; }


    public void addItem(MenuItem item) { items.add(item); }
    public boolean removeItemById(int itemId) {
        return items.removeIf(m -> m.getId() == itemId);
    }


    public double totalPrice() {
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }


    @Override
    public String toString() {
        return String.format("Order[id=%d, customer=%d, items=%s, total=Rs.%.2f]",
                orderId, customerId, items, totalPrice());
    }
}
