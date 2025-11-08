package com.muskan.AirlineReservationSystem.ServicesImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.Security.UserPrincipal;
import com.muskan.AirlineReservationSystem.model.User;
import com.muskan.AirlineReservationSystem.repository.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {
 
	@Autowired
	private UserRepo repo;
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		
		User user = repo.findByUsername(username);
		if(user == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		return new UserPrincipal(user);
	}


}
