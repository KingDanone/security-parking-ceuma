package com.securityparking.api.dto;

import com.securityparking.api.model.Pessoa;
import com.securityparking.api.model.Role;
import com.securityparking.api.model.Veiculo;
import java.util.Set;
import java.util.stream.Collectors;

public record PessoaResponseDTO(
    Long id,
    String nome,
    Boolean ativo,
    Set<RoleDTO> roles,
    Set<VeiculoSimplesDTO> veiculos
) {
    public static PessoaResponseDTO fromEntity(Pessoa p) {
        return new PessoaResponseDTO(
            p.getId(),
            p.getNome(),
            p.getAtivo(),
            p.getRoles().stream().map(RoleDTO::fromEntity).collect(Collectors.toSet()),
            p.getVeiculos().stream().map(VeiculoSimplesDTO::fromEntity).collect(Collectors.toSet())
        );
    }
}

record VeiculoSimplesDTO(String placa, String modelo) {
    public static VeiculoSimplesDTO fromEntity(Veiculo v) {
        return new VeiculoSimplesDTO(v.getPlaca(), v.getModelo());
    }
}

record RoleDTO(Long id, String funcao) {
    public static RoleDTO fromEntity(Role r) {
        return new RoleDTO(r.getId(), r.getFuncao());
    }
}