package com.medshop.medical_store;

public class Product {
    private String name;
    private double price;
    private String img;
    private String description; // Добавили описание

    public Product(String name, double price, String img, String description) {
        this.name = name;
        this.price = price;
        this.img = img;
        this.description = description;
    }
    // Геттеры
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getImg() { return img; }
    public String getDescription() { return description; }
}