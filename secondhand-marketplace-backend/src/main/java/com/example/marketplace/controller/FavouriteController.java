package com.example.marketplace.controller;

import com.example.marketplace.entity.Favourite;
import com.example.marketplace.entity.Product;
import com.example.marketplace.entity.User;
import com.example.marketplace.repository.FavouriteRepository;
import com.example.marketplace.repository.ProductRepository;
import com.example.marketplace.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favourites")
@CrossOrigin(origins = "*")
public class FavouriteController {

    private final FavouriteRepository favouriteRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public FavouriteController(FavouriteRepository favouriteRepository,
                               UserRepository userRepository,
                               ProductRepository productRepository) {
        this.favouriteRepository = favouriteRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addToFavourites(@RequestBody Favourite fav) {
        if (fav.getUser() == null || fav.getProduct() == null) {
            return ResponseEntity.badRequest().body("User or Product is null");
        }

        int userId = fav.getUser().getId();
        int productId = fav.getProduct().getId();

        User user = userRepository.findById(userId).orElse(null);
        Product product = productRepository.findById(productId).orElse(null);

        if (user == null || product == null) {
            return ResponseEntity.badRequest().body("Invalid user or product ID");
        }

        boolean alreadyExists = favouriteRepository.existsByUserAndProduct(user, product);
        if (alreadyExists) {
            return ResponseEntity.badRequest().body("Product already in favourites");
        }

        Favourite newFav = new Favourite();
        newFav.setUser(user);
        newFav.setProduct(product);

        Favourite saved = favouriteRepository.save(newFav);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getFavouritesByUser(@PathVariable int userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return ResponseEntity.badRequest().body("User not found");

        List<Favourite> favourites = favouriteRepository.findByUser(user);
        return ResponseEntity.ok(favourites);
    }

    @DeleteMapping("/remove/{userId}/{productId}")
    public ResponseEntity<?> removeFavourite(@PathVariable int userId, @PathVariable int productId) {
        User user = userRepository.findById(userId).orElse(null);
        Product product = productRepository.findById(productId).orElse(null);

        if (user == null || product == null) {
            return ResponseEntity.badRequest().body("User or Product not found");
        }

        favouriteRepository.deleteByUserAndProduct(user, product);
        return ResponseEntity.ok("Favourite removed");
    }
}  // ✅ <-- This is the closing brace you're probably missing
