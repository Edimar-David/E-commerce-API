package com.novastack.ecommerce.modules.auth.controller;


import com.novastack.ecommerce.modules.auth.service.AuthService;
import com.novastack.ecommerce.modules.auth.dto.response.UserResponseDTO;
import com.novastack.ecommerce.modules.auth.dto.request.LoginRequestDTO;
import com.novastack.ecommerce.modules.auth.dto.request.RegisterRequestDTO;
import com.novastack.ecommerce.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;
    private final TokenService tokenService;

    public AuthController(AuthService service, TokenService tokenService) {
        this.service = service;
        this.tokenService = tokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequestDTO dto){
        service.register(dto);

        return ResponseEntity.noContent().build();
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto){
        UserResponseDTO response = service.login(dto);

        return ResponseEntity.ok(response);
    }
}
