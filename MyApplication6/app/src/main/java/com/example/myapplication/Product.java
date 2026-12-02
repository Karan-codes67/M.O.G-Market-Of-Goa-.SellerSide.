package com.example.myapplication;

public class Product {
    public String id;
    public String name;
    public String type;
    public double price;
    public String address;
    public boolean available;

    public Product() {} // required for Firestore

    public Product(String name, String type, double price, String address, boolean available) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.address = address;
        this.available = available;
    }
}