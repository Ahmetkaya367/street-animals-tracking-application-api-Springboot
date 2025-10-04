package com.hayvanapp.controller;

import com.hayvanapp.dto.LoginRequest;
import com.hayvanapp.dto.RegisterRequest;
import com.hayvanapp.entity.User;
import com.hayvanapp.service.UserService;
import com.hayvanapp.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    // Kullanıcı kayıt endpoint'i
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest request) {
        // DTO'dan User entity'si oluştur
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());

        User created = userService.registerUser(user);
        return ResponseEntity.ok(created);
    }

    // Login endpoint'i
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        String token = userService.login(request);
        return ResponseEntity.ok(token);
    }
}
