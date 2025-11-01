package com.tnsif.onlineshopping.services;
import com.tnsif.onlineshopping.entities.customer;
import java.util.*;

public class customerservice {
    private static List<customer> customers = new ArrayList<>();

    public void addCustomer(customer c) { customers.add(c); }
    public List<customer> getAllCustomers() { return customers; }

    public customer getCustomerById(int id) {
        for (customer c : customers)
            if (c.getUserId() == id) return c;
        return null;
    }
}