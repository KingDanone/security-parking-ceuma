package com.securityparking.api.dto;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.model.TipoEvento;
import java.time.OffsetDateTime;
import java.util.stream.Collectors;
import java.util.Set;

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
    VeiculoSimplesDTO veiculo,
    PessoaSimplificadaDTO pessoa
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
            r.getVeiculo() != null ? VeiculoSimplesDTO.fromEntity(r.getVeiculo()) : null,
            r.getPessoa() != null ? PessoaSimplificadaDTO.fromEntity(r.getPessoa()) : null
        );
    }

    public record PessoaSimplificadaDTO(
        Long id,
        String nome,
        Boolean ativo,
        Set<RoleSimplesDTO> roles
    ) {
        public static PessoaSimplificadaDTO fromEntity(com.securityparking.api.model.Pessoa p) {
            return new PessoaSimplificadaDTO(
                p.getId(),
                p.getNome(),
                p.getAtivo(),
                p.getRoles().stream().map(RoleSimplesDTO::fromEntity).collect(Collectors.toSet())
            );
        }
    }
}