package com.example.marketplace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // ✅ 1. Email to Seller when order is placed
    public void sendOrderNotification(String toEmail, String buyerName, String productName) {
        String subject = "New Order Received on ReuseHub";
        String body = "Hello,\n\n" +
                "You have received a new order for your product: " + productName + ".\n" +
                "Buyer Name: " + buyerName + "\n\n" +
                "Please confirm the order in your Sell Dashboard.\n\n" +
                "Thank you,\nReuseHub Team";

        sendEmail(toEmail, subject, body);
    }

    // ✅ 2. Email to Buyer after order is confirmed
    public void sendConfirmationToBuyer(String toEmail, String sellerName, String productName) {
        String subject = "Your Order is Confirmed!";
        String body = "Hi,\n\n" +
                "Your order for '" + productName + "' has been confirmed by the seller.\n\n" +
                "Thank you for shopping with ReuseHub!\n\n" +
                "ReuseHub Team";

        sendEmail(toEmail, subject, body);
    }
    


    // ✅ Reusable send method
    private void sendEmail(String toEmail, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom("reusehub44@gmail.com"); // Your app email

        try {
            mailSender.send(message);
            System.out.println("Email sent successfully to " + toEmail);
        } catch (Exception e) {
            System.err.println("❌ Error sending email to " + toEmail + ": " + e.getMessage());
        }
    }
}
