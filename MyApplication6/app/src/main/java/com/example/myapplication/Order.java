package com.example.myapplication;

import com.google.firebase.Timestamp;

public class Order {
    public String id;
    public String itemName;
    public int quantity;
    public double totalPrice;
    public Timestamp orderTime;

    public Order() {} // required for Firestore

    public Order(String itemName, int quantity, double totalPrice, Timestamp orderTime) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.orderTime = orderTime;
    }
}