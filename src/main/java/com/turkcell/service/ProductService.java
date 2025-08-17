package com.turkcell.service;

import com.turkcell.entity.Product;
import com.turkcell.repository.IRepository;

public class ProductService
{
    private IRepository<Product> productRepository;

    public ProductService(IRepository<Product> productRepository) {
        this.productRepository = productRepository;
    }

    // Ürün kaydetme
    public void save(Product product) {
        productRepository.save(product);
    }

    // Belirli ürünün stok bilgisini getir
    public int getStock(int productId) {
        Product p = productRepository.findById(productId);
        if (p == null) {
            return 0; // ürün yoksa 0 döndür
        }
        return p.getStock(); // Product entity içinde stock alanı var
    }

    // Yeterli stok var mı?
    public boolean hasStock(int productId, int quantity) {
        Product p = productRepository.findById(productId);
        return p != null && p.getStock() >= quantity;
    }
}
