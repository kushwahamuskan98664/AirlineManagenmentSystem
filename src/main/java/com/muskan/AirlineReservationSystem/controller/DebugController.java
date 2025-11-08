package com.muskan.AirlineReservationSystem.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/debug")
public class DebugController {
    
    @GetMapping("/auth")
    public String checkAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            return String.format(
                "Authenticated: %s, Username: %s, Authorities: %s, Principal: %s",
                auth.isAuthenticated(),
                auth.getName(),
                auth.getAuthorities(),
                auth.getPrincipal().getClass().getSimpleName()
            );
        }
        return "No authentication found";
    }
}
