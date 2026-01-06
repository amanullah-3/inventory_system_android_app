package com.simpleinventory;

public class Product {
    private String name;
    private int quantity;
    private double price;
    private String category;

    public Product(String name, int quantity, double price, String category) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFormattedPrice() {
        return String.format("$%.2f", price);
    }

    public boolean isLowStock() {
        return quantity < 10;
    }
}