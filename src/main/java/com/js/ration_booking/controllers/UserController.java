package com.js.ration_booking.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.js.ration_booking.entity.User;
import com.js.ration_booking.services.UserService;
@RestController
@RequestMapping("/api/users")
public class UserController {
	 private final UserService userService;
	 
	    public UserController(UserService userService) {
	        this.userService = userService;
	    }
	 
	    // Step 1: Register
	    @PostMapping("/register")
	    public ResponseEntity<User> registerUser(
	            @RequestParam String name,
	            @RequestParam String rationNumber,
	            @RequestParam String phoneNumber) {
	        User user = userService.registerUser(name, rationNumber, phoneNumber);
	        return ResponseEntity.ok(user);
	    }
	 
	    // Step 2: Set password
	    @PostMapping("/set-password")
	    public ResponseEntity<String> setPassword(
	            @RequestParam String rationNumber,
	            @RequestParam String password,
	            @RequestParam String confirmPassword) {
	        boolean success = userService.setPassword(rationNumber, password, confirmPassword);
	        if (success) {
	            return ResponseEntity.ok("Password set successfully!");
	        } else {
	            return ResponseEntity.badRequest().body("Password mismatch or user not found!");
	        }
	    }
	 
	    // Step 3: Login
	    @PostMapping("/login")
	    public ResponseEntity<String> login(
	            @RequestParam String rationNumber,
	            @RequestParam String password) {
	        boolean success = userService.login(rationNumber, password);
	        if (success) {
	            return ResponseEntity.ok("Login successful!");
	        } else {
	            return ResponseEntity.badRequest().body("Invalid ration number or password!");
	        }
	    }
}
