package com.example.marketplace.controller;

import com.example.marketplace.entity.User;
import com.example.marketplace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequestMapping("/api/users")
@CrossOrigin // Optional: to allow frontend requests from different origins
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MessageSource messageSource;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        System.out.println("✅ Received User: " + user);
        return ResponseEntity.ok(userService.register(user));
    }

    @GetMapping("/email")
    public ResponseEntity<User> getByEmail(@RequestParam String email) {
        return ResponseEntity.of(userService.getByEmail(email));
    }

    // ✅ New: Localized welcome message
   @GetMapping("/welcome")
    public ResponseEntity<String> getWelcomeMessage(@RequestParam(value = "lang", required = false) String lang) {
    Locale locale = (lang != null) ? Locale.forLanguageTag(lang) : Locale.ENGLISH;
    String message = messageSource.getMessage("welcome", null, locale);
    return ResponseEntity.ok(message);
}

}
