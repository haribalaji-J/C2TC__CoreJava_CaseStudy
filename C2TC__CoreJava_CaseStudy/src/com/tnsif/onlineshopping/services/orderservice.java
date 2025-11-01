package com.tnsif.onlineshopping.services;
import com.tnsif.onlineshopping.entities.*;
import java.util.*;

public class orderservice {
    private static List<order> orders = new ArrayList<>();

    public void placeOrder(customer customer) {
        List<productquantitypair> orderItems = new ArrayList<>();
        for (Map.Entry<product, Integer> entry : customer.getShoppingCart().getItems().entrySet()) {
            product p = entry.getKey();
            int qty = entry.getValue();
            if (p.getStockQuantity() >= qty) {
                p.setStockQuantity(p.getStockQuantity() - qty);
                orderItems.add(new productquantitypair(p, qty));
            }
        }
        order order = new order(customer, orderItems);
        orders.add(order);
        customer.getOrders().add(order);
        customer.getShoppingCart().clearCart();
    }

    public List<order> getAllOrders() { return orders; }

    public void updateOrderStatus(int orderId, String status) {
        for (order o : orders)
            if (o.getOrderId() == orderId)
                o.setStatus(status);
    }

    public List<order> getOrdersByCustomer(int customerId) {
        List<order> result = new ArrayList<>();
        for (order o : orders)
            if (o.getCustomer().getUserId() == customerId)
                result.add(o);
        return result;
    }
}