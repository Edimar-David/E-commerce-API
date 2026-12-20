package com.novastack.ecommerce.modules.auth.controller;


import com.novastack.ecommerce.modules.auth.service.AuthService;
import com.novastack.ecommerce.modules.auth.dto.response.AuthenticatedResponseDTO;
import com.novastack.ecommerce.modules.auth.dto.request.LoginRequestDTO;
import com.novastack.ecommerce.modules.auth.dto.request.RegisterRequestDTO;
import com.novastack.ecommerce.infra.security.TokenService;
import com.novastack.ecommerce.modules.auth.service.OtpService;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;


@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;
    private final TokenService tokenService;
    private final OtpService otpService;


    public AuthController(AuthService service, TokenService tokenService, OtpService otpService) {
        this.service = service;
        this.tokenService = tokenService;
        this.otpService = otpService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequestDTO dto) throws MessagingException, IOException {
        service.register(dto);
        otpService.createOtp(dto.email(), "OtpEmailCreateAccount.html");

        return ResponseEntity.noContent().build();
    }
    @PostMapping("/login")
    public ResponseEntity<AuthenticatedResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto){
        AuthenticatedResponseDTO response = service.login(dto);

        return ResponseEntity.ok(response);
    }
}
