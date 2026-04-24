package com.securityparking.api.dto;

import jakarta.validation.constraints.NotBlank;

public record RoleRequestDTO(
    @NotBlank(message = "Função é obrigatória")
    String funcao
) {}