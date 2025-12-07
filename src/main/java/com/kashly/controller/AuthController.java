package com.kashly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kashly.dto.ApiResponse;
import com.kashly.dto.LoginRequest;
import com.kashly.dto.RegisterRequest;
import com.kashly.service.AuthService;

@RestController
@RequestMapping("/api/users/auth")
public class AuthController {

	@Autowired
	private AuthService service;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest req) {
		try {
			service.register(req);
			return ResponseEntity.ok(new ApiResponse<>(true, "User registered", null));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null));
		}
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
		try {
			String jwt = service.login(req);
			return ResponseEntity.ok(new ApiResponse<>(true, "Login successful", jwt));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(401).body(new ApiResponse<>(false, "Invalid credentials", null));
		} catch (IllegalStateException e) {
			return ResponseEntity.status(403).body(new ApiResponse<>(false, e.getMessage(), null));
		}
	}
}
