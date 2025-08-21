package com.example.marketplace.repository;

import com.example.marketplace.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    // ✅ Fetch products posted by a specific user
    List<Product> findByUser_Id(Long userId);
    List<Product> findByCategoryAndSoldFalse(String category);

}
