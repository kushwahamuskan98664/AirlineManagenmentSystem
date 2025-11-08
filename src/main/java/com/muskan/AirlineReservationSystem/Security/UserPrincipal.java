package com.muskan.AirlineReservationSystem.Security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.muskan.AirlineReservationSystem.model.User;

import java.util.Collection;
import java.util.Collections;

public class UserPrincipal implements UserDetails {

    
    private User user;

    public UserPrincipal(User user) {
		this.user = user;
	}

	@Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // You can return roles/authorities here.
        // For now, returning empty list.
		
		String role = user.getRole();
		 if (role != null && !role.startsWith("ROLE_")) {
	            role = "ROLE_" + role;
	        }
		 System.out.println("UserPrincipal - Username: " + user.getUsername() + ", Role: " + role);
        return Collections.singleton(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // account never expires
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // account never locked
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // credentials never expire
    }

    @Override
    public boolean isEnabled() {
        return true; // user is always enabled
    }
}
