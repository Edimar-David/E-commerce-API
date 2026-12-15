package com.novastack.ecommerce.Service;

import com.novastack.ecommerce.dto.auth.UserResponseDTO;
import com.novastack.ecommerce.dto.auth.login.LoginRequestDTO;
import com.novastack.ecommerce.dto.auth.register.RegisterRequestDTO;
import com.novastack.ecommerce.model.auth.Customer;
import com.novastack.ecommerce.model.auth.User;
import com.novastack.ecommerce.repository.CustomerRepository;
import com.novastack.ecommerce.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository repository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder, CustomerRepository customerRepository) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.customerRepository = customerRepository;
    }

    public void register(RegisterRequestDTO dto) {
        Optional<User> userOptional = this.repository.findByEmail(dto.email());
        if(userOptional.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        Customer customer = new Customer(dto.name(), dto.email(), passwordEncoder.encode(dto.password()), dto.phone());
        this.customerRepository.save(customer);
        return;

    }

    public UserResponseDTO login(@Valid LoginRequestDTO dto) {
        Optional<User> userOptional = this.repository.findByEmail(dto.email());
        if(userOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        if(!passwordEncoder.matches(dto.password(), userOptional.get().getPassword())){
            throw new IllegalArgumentException("Invalid email or password");
        }
        return convertToUserResponseDTO(userOptional.get());
    }

    private UserResponseDTO convertToUserResponseDTO(User user){
        UserResponseDTO responseDTO = new UserResponseDTO(
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
        return responseDTO;
    }
}
