package com.js.ration_booking.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.js.ration_booking.entity.User;
import com.js.ration_booking.repository.UserRepository;
@Service
public class UserService {
	 private final UserRepository userRepository;
	 
	    public UserService(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
	 
	    // Step 1: Register basic details
	    public User registerUser(String name, String rationNumber, String phoneNumber) {
	        User user = new User();
	        user.setName(name);
	        user.setRationNumber(rationNumber);
	        user.setPhoneNumber(phoneNumber);
	return userRepository.save(user);
	    }
	 
	    // Step 2: Set password
	    public boolean setPassword(String rationNumber, String password, String confirmPassword) {
	        if (!password.equals(confirmPassword)) {
	            return false; // Passwords don't match
	        }
	        Optional<User> optionalUser = userRepository.findByRationNumber(rationNumber);
	        if (optionalUser.isPresent()) {
	            User user = optionalUser.get();
	            user.setPassword(password); // ⚠️ In real apps, hash the password
	userRepository.save(user);
	            return true;
	        }
	        return false; // User not found
	    }
	 
	    // Step 3: Login
	    public boolean login(String rationNumber, String password) {
	        Optional<User> optionalUser = userRepository.findByRationNumber(rationNumber);
	return optionalUser.map(user -> user.getPassword().equals(password)).orElse(false);
	    }
}
