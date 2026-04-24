package com.securityparking.api.dto;

import com.securityparking.api.model.Role;
import java.io.Serializable;

public record RoleSimplesDTO(
    Long id,
    String funcao
) implements Serializable {
    public static RoleSimplesDTO fromEntity(Role r) {
        return new RoleSimplesDTO(r.getId(), r.getFuncao());
    }
}