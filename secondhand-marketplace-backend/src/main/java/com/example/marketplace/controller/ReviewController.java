package com.example.marketplace.controller; // Replace with your actual package name

import com.example.marketplace.entity.Review;
import com.example.marketplace.repository.ReviewRepository;
import com.example.marketplace.repository.ProductRepository;
import com.example.marketplace.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    @PostMapping
    public ResponseEntity<Review> createReview(@RequestBody Map<String, Object> payload) {
        int productId = (int) payload.get("productId");
        int userId = (int) payload.get("userId");
        int rating = (int) payload.get("rating");
        String comment = (String) payload.get("comment");

        Review review = new Review();
        review.setProduct(productRepo.findById(productId).orElse(null));
        review.setUser(userRepo.findById(userId).orElse(null));
        review.setRating(rating);
        review.setComment(comment);

        return ResponseEntity.ok(reviewRepo.save(review));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getProductReviews(@PathVariable int productId) {
        return ResponseEntity.ok(reviewRepo.findByProductId(productId));
    }
}
