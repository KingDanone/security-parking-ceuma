package com.securityparking.api.dto;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.model.TipoEvento;
import java.time.OffsetDateTime;

public record RegistroResponseDTO(
    Long id,
    String idEvento,
    TipoEvento tipo,
    String placa,
    OffsetDateTime timestamp,
    String idCamera,
    String urlImagem,
    StatusRegistro status,
    OffsetDateTime timestampSaida,
    Long duracaoMinutos,
    VeiculoResponseDTO veiculo,
    PessoaResponseDTO pessoa
) {
    public static RegistroResponseDTO fromEntity(Registro r) {
        return new RegistroResponseDTO(
            r.getId(),
            r.getIdEvento(),
            r.getTipo(),
            r.getPlaca(),
            r.getTimestamp(),
            r.getIdCamera(),
            r.getUrlImagem(),
            r.getStatus(),
            r.getTimestampSaida(),
            r.getDuracaoMinutos(),
            r.getVeiculo() != null ? VeiculoResponseDTO.fromEntity(r.getVeiculo()) : null,
            r.getPessoa() != null ? PessoaResponseDTO.fromEntity(r.getPessoa()) : null
        );
    }
}