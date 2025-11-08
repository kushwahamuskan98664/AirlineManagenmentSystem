package com.muskan.AirlineReservationSystem.ServicesImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.model.User;
import com.muskan.AirlineReservationSystem.repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo repo;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	public User saveUser(User user) {
		if (user.getRole() != null && !user.getRole().startsWith("ROLE_")) {
            user.setRole("ROLE_" + user.getRole());
        }
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

}
