package com.securityparking.api.dto;

import com.securityparking.api.model.Veiculo;
import java.io.Serializable;

public record VeiculoSimplesDTO(
    String placa,
    String modelo
) implements Serializable {
    public static VeiculoSimplesDTO fromEntity(Veiculo v) {
        return new VeiculoSimplesDTO(v.getPlaca(), v.getModelo());
    }
}