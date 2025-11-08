package com.muskan.AirlineReservationSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.muskan.AirlineReservationSystem.model.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
	User findByUsername(String username);
	

}
