package com.turkcell.service;

import com.turkcell.entity.Customer;
import com.turkcell.entity.Order;
import com.turkcell.entity.OrderItem;
import com.turkcell.entity.Product;
import com.turkcell.repository.IRepository;

import java.time.LocalDateTime;
import java.util.List;

public class OrderService {

    // DI: sipariş, müşteri ve ürün repository'leri
    private  IRepository<Customer> customerRepository;
    private  IRepository<Product> productRepository;
    private  IRepository<Order> orderRepository;

    public OrderService(IRepository<Order> orderRepository,
                        IRepository<Customer> customerRepository,
                        IRepository<Product> productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    /**
     * Sipariş oluşturma akışı:
     * 1) müşteri kontrolü
     * 2) item listesi ve quantity kontrolü
     * 3) ürünleri yükle + stok kontrolü (tamamı geçmeli)
     * 4) fiyat snapshot + total hesapla
     * 5) stok düş + ürünleri kaydet
     * 6) order oluştur + kaydet + döndür
     */
    public Order createOrder(int customerId, List<OrderItem> items) {
        // TODO: 1) müşteri kontrolü
        // Customer customer = customerRepository.findById(customerId);
        // if (customer == null) { /* hata/return null */ }

        // TODO: 2) items boş mu? quantity >= 1 mi? (geçersizse durdur)

        // TODO: 3) her item için product getir + stok yeterli mi? (biri bile yetmezse durdur)

        double totalPrice = 0.0;

        // TODO: 4) fiyat snapshot + total hesapla (item.setPrice(product.getPrice()); total += ...)

        // TODO: 5) stok düş (product.setStock(product.getStock() - item.getQuantity()); productRepository.save(product);)

        // TODO: 6) order nesnesini oluştur
        // Order order = new Order();
        // order.setCustomerId(customerId);
        // order.setItems(items);
        // order.setTotalPrice(totalPrice);
        // order.setCreatedAt(LocalDateTime.now().toString());
        // orderRepository.save(order);
        // return order;

        return null; // TODO: yukarıyı doldurduğunda gerçek order döndür
    }

    // Opsiyonel: id ile sipariş getir
    public Order findById(int id) {
        return orderRepository.findById(id);
    }

    // Opsiyonel: tüm siparişleri listele
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
