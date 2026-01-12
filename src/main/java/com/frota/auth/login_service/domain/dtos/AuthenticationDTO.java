package com.frota.auth.login_service.domain.dtos;

import jakarta.validation.constraints.NotBlank;

public record AuthenticationDTO(
        @NotBlank(message = "O login é obrigatório")
        String login,

        @NotBlank(message = "A palavra-passe é obrigatória")
        String password
) {}