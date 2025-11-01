package com.tnsif.onlineshopping.services;
import com.tnsif.onlineshopping.entities.product;
import java.util.*;

public class productservice {
    private static List<product> products = new ArrayList<>();

    public void addProduct(product product) { products.add(product); }
    public void removeProduct(int id) { products.removeIf(p -> p.getProductId() == id); }
    public List<product> getAllProducts() { return products; }

    public product getProductById(int id) {
        for (product p : products)
            if (p.getProductId() == id) return p;
        return null;
    }
}