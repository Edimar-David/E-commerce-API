package com.novastack.ecommerce.modules.auth.service;

import com.novastack.ecommerce.modules.auth.dto.request.LoginRequestDTO;
import com.novastack.ecommerce.modules.auth.dto.response.AuthenticatedResponseDTO;
import com.novastack.ecommerce.modules.auth.repository.PendingCustomerRepository;
import com.novastack.ecommerce.modules.users.model.Customer;
import com.novastack.ecommerce.modules.users.model.User;
import com.novastack.ecommerce.modules.users.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PendingCustomerRepository pendingCustomerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    //login
    @Test
    void should_GenerateToken_When_CredentialsAreValid() {
        LoginRequestDTO dto = new LoginRequestDTO(
                "teste@email.com",
                "password123"
        );

        when(userRepository.findByEmail(dto.email())).thenReturn(
                Optional.of(new User(
                                    "name",
                                    "teste@email.com",
                                    "password123",
                                    "34 999999999"
                            ) {
                            }
                )
        );

        when(passwordEncoder.matches(dto.password(), "password123")).thenReturn(true);

        AuthenticatedResponseDTO result = authService.login(dto);

        assertNotNull(result);

    }

    @Test
    void should_ThrowAuthenticationException_When_UserDoesNotExist() {
        LoginRequestDTO dto = new LoginRequestDTO(
                "teste@email.com",
                "password123"
        );

        when(userRepository.findByEmail(dto.email())).thenReturn(
                Optional.empty());



        assertThrows(
                IllegalArgumentException.class,
                () -> authService.login(dto)
        );


        verify(passwordEncoder, never()).matches(anyString(), anyString());
    }



    //register

    //reset password
}
