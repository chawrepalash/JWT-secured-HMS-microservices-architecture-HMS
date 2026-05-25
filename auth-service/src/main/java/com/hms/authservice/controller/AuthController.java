package com.hms.authservice.controller;
import com.hms.authservice.dto.AuthRequest;

import com.hms.authservice.entity.User;
import com.hms.authservice.repository.UserRepository;
import com.hms.authservice.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;

    // REGISTER USER
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return repo.save(user);
    }

    // LOGIN USER + GENERATE JWT
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        if(request.getUsername().equals("admin")
                && request.getPassword().equals("admin123")) {

            return JwtUtil.generateToken(
                    request.getUsername()
            );
        }

        return "Invalid Credentials";
    }
}