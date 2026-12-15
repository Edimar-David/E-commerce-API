package com.novastack.ecommerce.controller.auth;


import com.novastack.ecommerce.Service.AuthService;
import com.novastack.ecommerce.dto.auth.UserResponseDTO;
import com.novastack.ecommerce.dto.auth.login.LoginRequestDTO;
import com.novastack.ecommerce.dto.auth.register.RegisterRequestDTO;
import com.novastack.ecommerce.infra.security.TokenService;
import jakarta.servlet.http.HttpServletResponse;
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
