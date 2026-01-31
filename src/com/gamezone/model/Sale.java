package com.gamezone.model;

import java.sql.Timestamp;

public class Sale {
    private int id;
    private int productId;
    private int quantity;
    private double total;
    private Timestamp saleDate;

    public Sale() {
    }

    public Sale(int id, int productId, int quantity, double total, Timestamp saleDate) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.total = total;
        this.saleDate = saleDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Timestamp getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(Timestamp saleDate) {
        this.saleDate = saleDate;
    }
}
