package com.example.studentcrud.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService implements UserDetailsService {
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("ravi".equals(username)) {
            return User.builder().username("ravi").password((new BCryptPasswordEncoder()
                    .encode("password"))).roles("USER").build();
        } else {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

    }
}
