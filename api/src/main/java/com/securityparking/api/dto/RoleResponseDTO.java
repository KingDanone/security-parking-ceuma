package com.securityparking.api.dto;

import com.securityparking.api.model.Role;
import java.io.Serializable;

public record RoleResponseDTO(
    Long id,
    String funcao
) implements Serializable {
    public static RoleResponseDTO fromEntity(Role r) {
        return new RoleResponseDTO(r.getId(), r.getFuncao());
    }
}