package com.example.marketplace.service;

import com.example.marketplace.entity.Product;
import com.example.marketplace.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public List<Product> getByUser(Long userId) {
        return productRepository.findByUser_Id(userId); // ✅ corrected method name
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id.intValue());
    }
}
