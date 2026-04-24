package com.securityparking.api.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;

public record PessoaRequestDTO(
    @NotBlank(message = "Nome é obrigatório") String nome
) {}