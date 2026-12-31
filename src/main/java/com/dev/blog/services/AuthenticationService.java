package com.dev.blog.services;

import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {
    UserDetails authenticate(String email, String password);
    // authenticate takes email and pwd authns user returns UserDetails
    String generateToken(UserDetails userDetails);
    // generateToken converts UserDetails into a jwt token
    UserDetails validateToken(String token);
    // validate token converts the token back to UserDetails
}
