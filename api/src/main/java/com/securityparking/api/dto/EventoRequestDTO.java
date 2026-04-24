package com.securityparking.api.dto;

import com.securityparking.api.model.TipoEvento;
import com.securityparking.api.validation.PastOrPresentTimestamp;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.OffsetDateTime;

public record EventoRequestDTO(
    @NotBlank String idEvento,
    @NotNull TipoEvento tipo,
    @NotBlank @Pattern(regexp = "^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$", message = "Placa inválida") String placa,
    @NotNull @PastOrPresentTimestamp OffsetDateTime timestamp,
    @NotBlank String idCamera,
    String urlImagem
) {}