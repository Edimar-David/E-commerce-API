package com.novastack.ecommerce.modules.auth.dto.request;

public record VerifyOtpDTO(
        String email,
        String code
) {
}
