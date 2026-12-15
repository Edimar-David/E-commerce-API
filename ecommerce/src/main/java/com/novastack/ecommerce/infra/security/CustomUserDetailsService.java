package com.novastack.ecommerce.infra.security;

import com.novastack.ecommerce.modules.users.model.Admin;
import com.novastack.ecommerce.modules.users.model.Customer;
import com.novastack.ecommerce.modules.users.model.User;
import com.novastack.ecommerce.modules.users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class CustomUserDetailsService  implements UserDetailsService {
    @Autowired
    private UserRepository repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.repository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String role;
        if (user instanceof Admin) {
            role = "ROLE_ADMIN";
        } else if (user instanceof Customer) {
            role = "ROLE_CUSTOMER";
        } else {
            throw new UsernameNotFoundException("Invalid user type");
        }

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                new ArrayList<>());
    }
}
