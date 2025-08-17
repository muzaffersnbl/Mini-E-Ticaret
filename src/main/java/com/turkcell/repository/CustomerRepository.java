package com.turkcell.repository;

import com.turkcell.entity.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements IRepository<Customer>
{
    List<Customer> customers = new ArrayList<>();

    @Override
    public Customer findById(int id) {
        return null;
    }

    @Override
    public List<Customer> findAll() {
        return customers;
    }

    @Override
    public void save(Customer customer) {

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


