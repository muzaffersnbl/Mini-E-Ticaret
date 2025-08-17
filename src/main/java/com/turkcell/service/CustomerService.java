package com.turkcell.service;

import com.turkcell.entity.Customer;
import com.turkcell.repository.IRepository;

public class CustomerService {

    private IRepository<Customer> customerRepository;
    public CustomerService(IRepository<Customer> customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Buraya if eklenebilir çünkü böyle her şekilde isim kaydediyoruz.
    public void save (Customer customer)
    {
         customerRepository.save(customer);
    }
    public Customer findById(int id)
    {
        return customerRepository.findById(id);  // ✅ repository’den gelen customer’ı döndür
    }

}
