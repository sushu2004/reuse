package com.example.marketplace.controller;

import com.example.marketplace.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmailTestController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test-email")
    public String sendTest() {
        try {
            emailService.sendOrderNotification("your-email@example.com", "Buyer", "Test Product");
            return "Test email sent!";
        } catch (Exception e) {
            return "Failed to send test email: " + e.getMessage();
        }
    }
}
