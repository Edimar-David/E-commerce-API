package com.novastack.ecommerce.modules.auth.service;

import com.novastack.ecommerce.modules.auth.dto.request.LoginRequestDTO;
import com.novastack.ecommerce.modules.auth.dto.request.RegisterRequestDTO;
import com.novastack.ecommerce.modules.auth.dto.response.AuthenticatedResponseDTO;
import com.novastack.ecommerce.modules.auth.model.PendingCustomer;
import com.novastack.ecommerce.modules.auth.repository.PendingCustomerRepository;
import com.novastack.ecommerce.modules.users.model.Customer;
import com.novastack.ecommerce.modules.users.model.User;
import com.novastack.ecommerce.modules.users.repository.CustomerRepository;
import com.novastack.ecommerce.modules.users.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository repository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private PendingCustomerRepository pendingCustomerRepository;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder, CustomerRepository customerRepository,  PendingCustomerRepository pendingCustomerRepository) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.customerRepository = customerRepository;
        this.pendingCustomerRepository = pendingCustomerRepository;
    }

    public void register(RegisterRequestDTO dto) {
        Optional<User> userOptional = this.repository.findByEmail(dto.email());
        if(userOptional.isPresent() || this.pendingCustomerRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Email already registered");
        }
        PendingCustomer pendingCustomer = new PendingCustomer(dto.name(), dto.email(), passwordEncoder.encode(dto.password()), dto.phone());
        this.pendingCustomerRepository.save(pendingCustomer);
        return;

    }

    public AuthenticatedResponseDTO login(@Valid LoginRequestDTO dto) {
        Optional<User> userOptional = this.repository.findByEmail(dto.email());
        if(userOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        if(!passwordEncoder.matches(dto.password(), userOptional.get().getPassword())){
            throw new IllegalArgumentException("Invalid email or password");
        }
        return convertToUserResponseDTO(userOptional.get());
    }

    private AuthenticatedResponseDTO convertToUserResponseDTO(User user){
        AuthenticatedResponseDTO responseDTO = new AuthenticatedResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
        return responseDTO;
    }

    @Transactional
    public User activatePendingUser(PendingCustomer pendingUser) {
        Customer user = new Customer(pendingUser.getName(), pendingUser.getEmail(), pendingUser.getPassword(), pendingUser.getPhone());
        this.repository.save(user);
        this.pendingCustomerRepository.delete(pendingUser);
        return user;
    }
}
