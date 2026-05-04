package com.food.foodapp.controller;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {

        String username = user.get("username");
        String password = user.get("password");

        // simple login (for project)
        if (username.equals("admin") && password.equals("1234")) {

            String token = Jwts.builder()
                    .setSubject(username)
                    .signWith(SignatureAlgorithm.HS256, "secretkey")
                    .compact();

            return Map.of("token", token);
        }

        return Map.of("error", "Invalid credentials");
    }
}
