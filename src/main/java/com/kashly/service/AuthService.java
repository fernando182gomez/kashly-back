package com.kashly.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kashly.dto.LoginRequest;
import com.kashly.dto.RegisterRequest;
import com.kashly.model.User;
import com.kashly.repository.UserRepository;
import com.kashly.util.JwtUtil;

import java.util.Map;

@Service
public class AuthService {

 private final UserRepository repo;
 private final PasswordEncoder encoder;

 public AuthService(UserRepository repo, PasswordEncoder encoder) {
     this.repo = repo;
     this.encoder = encoder;
 }

 public void register(RegisterRequest req) {
     repo.findByUser(req.getUser()).ifPresent(u -> {
         throw new IllegalArgumentException("User already registered");
     });

     User u = new User();
     u.setUser(req.getUser().trim().toLowerCase());
     u.setPassword(encoder.encode(req.getPassword())); // hash here
     u.setName(req.getName());
     u.setActive(req.getActive());
     repo.save(u);
 }

 public String login(LoginRequest req) {
     var user = repo.findByUser(req.user.trim().toLowerCase())
             .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

     if (user.getActive() != 1) {
         throw new IllegalStateException("User is not active");
     }

     // Verify hash with BCrypt
     if (!encoder.matches(req.password, user.getPassword())) {
         throw new IllegalArgumentException("Invalid user or password");
     }

     // Optional: return JWT
     return JwtUtil.generate(
             user.getId(),
             Map.of("user", user.getUser(), "name", user.getName()),
             60 * 60 * 8 // 8 hours
     );
 }
}
