package com.js.ration_booking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.js.ration_booking.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	 Optional<User> findByPhoneNumber(String phoneNumber);
	    Optional<User> findByRationNumber(String rationNumber);
}
