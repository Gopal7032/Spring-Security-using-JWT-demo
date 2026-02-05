package com.revature.springsecurityusingjwt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.revature.springsecurityusingjwt.entity.User;
import com.revature.springsecurityusingjwt.repository.UserRepository;
import com.revature.springsecurityusingjwt.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // ✅ Check if username already exists
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        // Encode password
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("USER");

        // Save user
        repo.save(user);

        return "Registered successfully";
    }


    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByUsername(user.getUsername())
                .orElse(null);

        if (dbUser == null) {
            return "User Not Found";
        }

        if (encoder.matches(
                user.getPassword(),
                dbUser.getPassword())) {

            return jwtUtil.generateToken(
                    user.getUsername());
        }

        return "Invalid Credentials";
    }
}

