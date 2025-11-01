package com.tnsif.onlineshopping.entities;
public class productquantitypair {
    private product product;
    private int quantity;

    public productquantitypair(product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public product getProduct() { return product; }
    public int getQuantity() { return quantity; }
}