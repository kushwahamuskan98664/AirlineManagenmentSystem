package com.muskan.AirlineReservationSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muskan.AirlineReservationSystem.ServicesImp.JwtService;
import com.muskan.AirlineReservationSystem.ServicesImp.UserService;
import com.muskan.AirlineReservationSystem.model.User;

@RestController
@RequestMapping("/auth")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	
	@PostMapping("/register")
	private User register(@RequestBody User user) {	
		return service.saveUser(user);
	}
	
	
	@PostMapping("/login")
	public String  login(@RequestBody User user){
		
		Authentication authentication = authenticationManager
				                        .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		if(authentication.isAuthenticated()) {
			return jwtService.generateToken(user.getUsername());
		}else {
			return "login failed";
		}
		
		
	}

}
