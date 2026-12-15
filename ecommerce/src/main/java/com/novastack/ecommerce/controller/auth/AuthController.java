package com.novastack.ecommerce.controller.auth;


import com.novastack.ecommerce.Service.AuthService;
import com.novastack.ecommerce.infra.security.TokenService;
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
}
