package com.securityparking.api.service;

import com.securityparking.api.dto.PessoaRequestDTO;
import com.securityparking.api.dto.PessoaResponseDTO;
import com.securityparking.api.exception.ResourceNotFoundException;
import com.securityparking.api.model.Pessoa;
import com.securityparking.api.model.Veiculo;
import com.securityparking.api.repository.PessoaRepository;
import com.securityparking.api.repository.RoleRepository;
import com.securityparking.api.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PessoaService {

    private final PessoaRepository repository;
    private final VeiculoRepository veiculoRepository;
    private final RoleRepository roleRepository;

    @Transactional
    public PessoaResponseDTO salvar(PessoaRequestDTO request) {
        Pessoa pessoa = Pessoa.builder().nome(request.nome()).build();
        Pessoa saved = repository.save(pessoa);
        return PessoaResponseDTO.fromEntity(saved);
    }

    public List<PessoaResponseDTO> listarTodas(int limit) {
        List<Pessoa> pessoas = repository.findAll();
        if (limit > 0) {
            pessoas = pessoas.stream().limit(limit).toList();
        }
        return pessoas.stream()
            .map(PessoaResponseDTO::fromEntity)
            .toList();
    }

    @Transactional
    public String vincularVeiculo(Long idPessoa, String placa) {
        Pessoa pessoa = repository.findById(idPessoa)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));

        Veiculo veiculo = veiculoRepository.findById(placa)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));

        if (pessoa.getVeiculos().contains(veiculo)) {
            return "Vínculo já existente";
        }

        pessoa.getVeiculos().add(veiculo);
        repository.save(pessoa);
        return String.format("Veículo %s vinculado à pessoa %s com sucesso", placa, pessoa.getNome());
    }

    @Transactional
    public String vincularRole(Long idPessoa, Long idRole) {
        Pessoa pessoa = repository.findById(idPessoa)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));

        com.securityparking.api.model.Role role = roleRepository.findById(idRole)
                .orElseThrow(() -> new ResourceNotFoundException("Role não encontrada"));

        if (pessoa.getRoles().contains(role)) {
            return "Vínculo já existente";
        }

        pessoa.getRoles().add(role);
        repository.save(pessoa);
        return String.format("Role %s vinculada à pessoa %s com sucesso", role.getFuncao(), pessoa.getNome());
    }

    @Transactional
    public void excluir(Long id) {
        Pessoa pessoa = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));
        pessoa.setAtivo(false);
        repository.save(pessoa);
    }
}
