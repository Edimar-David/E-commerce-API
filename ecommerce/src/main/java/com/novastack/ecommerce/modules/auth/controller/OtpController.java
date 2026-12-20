package com.novastack.ecommerce.modules.auth.controller;

import com.novastack.ecommerce.infra.security.TokenService;
import com.novastack.ecommerce.modules.auth.dto.request.VerifyOtpDTO;
import com.novastack.ecommerce.modules.auth.service.CookieService;
import com.novastack.ecommerce.modules.auth.service.OtpService;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/otp")
public class OtpController {

    private final TokenService tokenService;
    private final CookieService cookieService;
    private final OtpService otpService;

    public OtpController(TokenService tokenService, CookieService cookieService, OtpService otpService) {
        this.tokenService = tokenService;
        this.cookieService = cookieService;
        this.otpService = otpService;
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyOtp(@RequestBody VerifyOtpDTO verifyOtp, HttpServletResponse httpServletResponse){
        if (otpService.verify(verifyOtp.code(), verifyOtp.email())){
            otpService.activatePendingUser(verifyOtp.email());
        }

        return authenticateUser(verifyOtp.email(), httpServletResponse);
    }

    @NonNull
    private ResponseEntity<Void> authenticateUser(String email, HttpServletResponse httpServletResponse) {
        String token = this.tokenService.generateToken(email);
        cookieService.createCookie(token, httpServletResponse);

        return ResponseEntity.noContent().build();
    }
}
