package main.java.com.restaurant.services;

import main.java.com.restaurant.exceptions.DuplicateEntryException;
import main.java.com.restaurant.exceptions.ResourceNotFoundException;
import main.java.com.restaurant.models.MenuItem;
import main.java.com.restaurant.models.Order;

import java.util.HashMap;
import java.util.List;


public class OrderService {
    private final HashMap<Integer, Order> orderMap = new HashMap<>();


    public void createOrder(int orderId, int customerId) throws DuplicateEntryException {
        if (orderMap.containsKey(orderId)) throw new DuplicateEntryException("Order ID exists: " + orderId);
        orderMap.put(orderId, new Order(orderId, customerId));
    }


    public void addItemToOrder(int orderId, MenuItem item) throws ResourceNotFoundException {
        Order o = orderMap.get(orderId);
        if (o == null) throw new ResourceNotFoundException("Order not found: " + orderId);
        o.addItem(item);
    }


    public void removeItemFromOrder(int orderId, int itemId) throws ResourceNotFoundException {
        Order o = orderMap.get(orderId);
        if (o == null) throw new ResourceNotFoundException("Order not found: " + orderId);
        boolean removed = o.removeItemById(itemId);
        if (!removed) throw new ResourceNotFoundException("Item not found in order: " + itemId);
    }


    public List<Order> viewOrders() { return List.copyOf(orderMap.values()); }


    public void cancelOrder(int orderId) throws ResourceNotFoundException {
        if (!orderMap.containsKey(orderId)) throw new ResourceNotFoundException("Order not found: " + orderId);
        orderMap.remove(orderId);
    }


    public Order findById(int orderId) { return orderMap.get(orderId); }
}