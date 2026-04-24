package com.securityparking.api.dto;

import com.securityparking.api.model.TipoEvento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

public record EventoRequestDTO(
    @NotBlank String idEvento,
    @NotNull TipoEvento tipo,
    @NotBlank String placa,
    @NotNull OffsetDateTime timestamp,
    @NotBlank String idCamera,
    String urlImagem
) {}
