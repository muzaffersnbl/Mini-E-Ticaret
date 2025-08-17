package com.turkcell.repository;

import com.turkcell.entity.Order;

import java.util.List;

public class OrderRepository implements IRepository<Order>{
    @Override
    public Order findById(int id) {
        return null;
    }

    @Override
    public List<Order> findAll() {
        return List.of();
    }

    @Override
    public void save(Order order) {

    }

    @Override
    public boolean existsById(int id) {
        return false;
    }

    @Override
    public int count() {
        return 0;
    }

    @Override
    public void delete(Order order) {

    }
}
