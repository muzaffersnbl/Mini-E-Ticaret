package com.turkcell.entity;

import java.util.List;

public class Order {
private int id;
private int CustomerId;
private List<OrderItem> items;
private double TotalPrice;

    public Order(int id, int customerId, List<OrderItem> items, double totalPrice) {
        this.id = id;
        CustomerId = customerId;
        this.items = items;
        TotalPrice = totalPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return CustomerId;
    }

    public void setCustomerId(int customerId) {
        CustomerId = customerId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public double getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        TotalPrice = totalPrice;
    }
}
