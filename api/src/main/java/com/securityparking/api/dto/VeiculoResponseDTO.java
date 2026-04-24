package com.securityparking.api.dto;

import com.securityparking.api.model.Veiculo;
import java.util.Set;
import java.util.stream.Collectors;

public record VeiculoResponseDTO(
    String placa,
    String modelo
) {
    public static VeiculoResponseDTO fromEntity(Veiculo v) {
        return new VeiculoResponseDTO(
            v.getPlaca(),
            v.getModelo()
        );
    }
}