package com.securityparking.api.dto;

import com.securityparking.api.model.Pessoa;
import java.util.Set;

public record PessoaResponseDTO(
    Long id,
    String nome,
    Boolean ativo,
    Set<RoleSimplesDTO> roles,
    Set<VeiculoSimplesDTO> veiculos
) {
    public static PessoaResponseDTO fromEntity(Pessoa p) {
        return new PessoaResponseDTO(
            p.getId(),
            p.getNome(),
            p.getAtivo(),
            p.getRoles().stream().map(RoleSimplesDTO::fromEntity).collect(java.util.stream.Collectors.toSet()),
            p.getVeiculos().stream().map(VeiculoSimplesDTO::fromEntity).collect(java.util.stream.Collectors.toSet())
        );
    }
}