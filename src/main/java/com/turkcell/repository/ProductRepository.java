package com.turkcell.repository;

import com.turkcell.entity.Product;

import java.util.List;

public class ProductRepository implements IRepository<Product>{
    @Override
    public Product findById(int id) {
        return null;
    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public void save(Product product) {

    }

    @Override
    public boolean existsById(int id) {
        return false;
    }

    @Override
    public int count() {
        return 0;
    }

}
