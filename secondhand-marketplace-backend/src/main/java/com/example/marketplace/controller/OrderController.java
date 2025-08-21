package com.example.marketplace.controller;

import com.example.marketplace.entity.Order;
import com.example.marketplace.entity.Product;
import com.example.marketplace.entity.User;
import com.example.marketplace.repository.OrderRepository;
import com.example.marketplace.repository.ProductRepository;
import com.example.marketplace.repository.UserRepository;
import com.example.marketplace.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private EmailService emailService;

    // ✅ 1. Create Order and notify Seller
    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        Order order = new Order();
        Product product = productRepo.findById(request.getProductId()).orElse(null);
        User buyer = userRepo.findById(request.getBuyerId()).orElse(null);

        if (product == null || buyer == null) {
            throw new RuntimeException("Invalid product or buyer ID.");
        }

        order.setProduct(product);
        order.setBuyer(buyer);
        order.setStatus("PENDING");
        Order savedOrder = orderRepo.save(order);

        // ✅ Notify Seller
        User seller = product.getUser();
        if (seller != null && seller.getEmail() != null) {
            String sellerEmail = seller.getEmail();
            String buyerName = buyer.getName();
            String productName = product.getName();
            emailService.sendOrderNotification(sellerEmail, buyerName, productName);
        }

        return savedOrder;
    }

    // ✅ 2. Confirm Order and notify Buyer
    @PutMapping("/confirm/{orderId}")
    public String confirmOrder(@PathVariable int orderId) {
        Order order = orderRepo.findById(orderId).orElse(null);
        if (order == null) {
            return "Order not found.";
        }

        order.setStatus("CONFIRMED");
        orderRepo.save(order);

        // ✅ Mark the product as sold
        Product product = order.getProduct();
        if (product != null) {
            product.setSold(true); // 💡 set sold = true
            productRepo.save(product); // ✅ save the updated product
        }

        // ✅ Notify the buyer
        if (order.getBuyer() != null && order.getBuyer().getEmail() != null) {
            String buyerEmail = order.getBuyer().getEmail();
            String sellerName = product.getUser().getName();
            String productName = product.getName();
            emailService.sendConfirmationToBuyer(buyerEmail, sellerName, productName);
        }

        return "Order confirmed, product marked as sold, and email sent to buyer.";
    }



    // ✅ 3. Orders placed by a buyer
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable int userId) {
        return orderRepo.findByBuyerId(userId);
    }

    // ✅ 4. Orders received by a seller
    @GetMapping("/seller/{sellerId}")
    public List<Order> getOrdersBySeller(@PathVariable int sellerId) {
        return orderRepo.findByProduct_User_Id(sellerId);
    }

    // ✅ DTO
    static class OrderRequest {
        private int productId;
        private int buyerId;

        public int getProductId() {
            return productId;
        }

        public void setProductId(int productId) {
            this.productId = productId;
        }

        public int getBuyerId() {
            return buyerId;
        }

        public void setBuyerId(int buyerId) {
            this.buyerId = buyerId;
        }
    }
}
