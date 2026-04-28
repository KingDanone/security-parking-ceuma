package com.securityparking.api.service;

import com.securityparking.api.dto.VeiculoRequestDTO;
import com.securityparking.api.dto.VeiculoSimplesDTO;
import com.securityparking.api.model.Veiculo;
import com.securityparking.api.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VeiculoService {

    private final VeiculoRepository repository;

    @Transactional
    public VeiculoSimplesDTO salvar(VeiculoRequestDTO request) {
        if (repository.existsById(request.placa())) {
            throw new IllegalArgumentException("Placa já cadastrada");
        }
        Veiculo veiculo = Veiculo.builder()
            .placa(request.placa())
            .modelo(request.modelo())
            .build();
        Veiculo saved = repository.save(veiculo);
        return VeiculoSimplesDTO.fromEntity(saved);
    }

    public List<VeiculoSimplesDTO> listarTodos(int limit) {
        List<Veiculo> veiculos = repository.findAll();
        if (limit > 0) {
            veiculos = veiculos.stream().limit(limit).toList();
        }
        return veiculos.stream()
            .map(VeiculoSimplesDTO::fromEntity)
            .toList();
    }
}
