package main.java.com.restaurant.services;

import main.java.com.restaurant.exceptions.DuplicateEntryException;
import main.java.com.restaurant.exceptions.ResourceNotFoundException;
import main.java.com.restaurant.models.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class CustomerService {
    private final HashMap<Integer, Customer> customerMap = new HashMap<>();


    public void addCustomer(Customer c) throws DuplicateEntryException {
        if (customerMap.containsKey(c.getId()))
            throw new DuplicateEntryException("Customer ID exists: " + c.getId());
        customerMap.put(c.getId(), c);
    }


    public List<Customer> viewAll() { return new ArrayList<>(customerMap.values()); }


    public void updateCustomer(int id, String name, String phone) throws ResourceNotFoundException {
        Customer c = customerMap.get(id);
        if (c == null) throw new ResourceNotFoundException("Customer not found: " + id);
        c.setName(name); c.setPhone(phone);
    }


    public void deleteCustomer(int id) throws ResourceNotFoundException {
        if (!customerMap.containsKey(id)) throw new ResourceNotFoundException("Customer not found: " + id);
        customerMap.remove(id);
    }


    public Customer findById(int id) { return customerMap.get(id); }
}