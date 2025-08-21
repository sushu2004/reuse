package com.example.marketplace.repository;

import com.example.marketplace.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {

    // 🛒 Orders placed by the logged-in buyer
    List<Order> findByBuyerId(int buyerId);

    // ✅ Orders placed on products listed by a specific seller (used in Sell tab)
    List<Order> findByProduct_User_Id(int sellerId);
}
