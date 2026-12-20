package com.novastack.ecommerce.modules.auth.dto.response;

public record AuthenticatedResponseDTO(
        Long id,
        String name,
        String email,
        String phone
) {
}
